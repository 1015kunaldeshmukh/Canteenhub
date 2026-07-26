package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.AnalyticsSummaryResponse;
import com.canteenhub.backend.entity.CustomerOrder;
import com.canteenhub.backend.entity.OrderItem;
import com.canteenhub.backend.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class AnalyticsService {

    private static final DateTimeFormatter DAY_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final int TREND_DAYS = 14;
    private static final int TOP_ITEMS_LIMIT = 5;

    private final CustomerOrderRepository orderRepository;

    public AnalyticsService(CustomerOrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public AnalyticsSummaryResponse getSummary() {
        return build(orderRepository.findAllByOrderByPlacedAtDesc());
    }

    public AnalyticsSummaryResponse getSummaryForVendor(String vendorId) {
        return build(orderRepository.findByVendorIdOrderByPlacedAtDesc(vendorId));
    }

    private AnalyticsSummaryResponse build(List<CustomerOrder> orders) {
        AnalyticsSummaryResponse res = new AnalyticsSummaryResponse();

        double totalRevenue = orders.stream().mapToDouble(o -> o.getTotal() == null ? 0 : o.getTotal()).sum();
        long totalOrders = orders.size();

        res.setTotalRevenue(round2(totalRevenue));
        res.setTotalOrders(totalOrders);
        res.setAverageOrderValue(totalOrders == 0 ? 0 : round2(totalRevenue / totalOrders));

        Map<String, Long> byStatus = orders.stream()
                .collect(Collectors.groupingBy(o -> o.getStatus() == null ? "UNKNOWN" : o.getStatus().name(),
                        LinkedHashMap::new, Collectors.counting()));
        res.setOrdersByStatus(byStatus);

        res.setRevenueByDay(buildDailyTrend(orders));
        res.setTopItems(buildTopItems(orders));

        Map<String, Double> byVendor = new LinkedHashMap<>();
        for (CustomerOrder o : orders) {
            String key = o.getVendorName() != null ? o.getVendorName() : o.getVendorId();
            byVendor.merge(key, o.getTotal() == null ? 0 : o.getTotal(), Double::sum);
        }
        byVendor.replaceAll((k, v) -> round2(v));
        res.setRevenueByVendor(byVendor);

        long vegCount = 0;
        long nonVegCount = 0;
        for (CustomerOrder o : orders) {
            for (OrderItem item : o.getItems()) {
                if (item.isVeg()) vegCount += item.getQuantity() == null ? 0 : item.getQuantity();
                else nonVegCount += item.getQuantity() == null ? 0 : item.getQuantity();
            }
        }
        Map<String, Long> vegSplit = new LinkedHashMap<>();
        vegSplit.put("veg", vegCount);
        vegSplit.put("nonVeg", nonVegCount);
        res.setVegVsNonVeg(vegSplit);

        return res;
    }

    private List<AnalyticsSummaryResponse.DailyRevenuePoint> buildDailyTrend(List<CustomerOrder> orders) {
        ZoneId zone = ZoneId.systemDefault();
        Map<String, double[]> byDay = new LinkedHashMap<>(); // [revenue, count]

        LocalDate today = LocalDate.now(zone);
        for (int i = TREND_DAYS - 1; i >= 0; i--) {
            byDay.put(today.minusDays(i).format(DAY_FORMAT), new double[]{0, 0});
        }

        for (CustomerOrder o : orders) {
            if (o.getPlacedAt() == null) continue;
            String day = o.getPlacedAt().atZone(zone).toLocalDate().format(DAY_FORMAT);
            double[] bucket = byDay.get(day);
            if (bucket != null) {
                bucket[0] += o.getTotal() == null ? 0 : o.getTotal();
                bucket[1] += 1;
            }
        }

        return byDay.entrySet().stream()
                .map(e -> new AnalyticsSummaryResponse.DailyRevenuePoint(e.getKey(), round2(e.getValue()[0]), (long) e.getValue()[1]))
                .collect(Collectors.toList());
    }

    private List<AnalyticsSummaryResponse.TopItem> buildTopItems(List<CustomerOrder> orders) {
        Map<String, Double> revenueByName = new HashMap<>();
        Map<String, Long> qtyByName = new HashMap<>();

        for (CustomerOrder o : orders) {
            for (OrderItem item : o.getItems()) {
                String name = item.getName() == null ? "Unknown" : item.getName();
                long q = item.getQuantity() == null ? 0 : item.getQuantity();
                double rev = (item.getPrice() == null ? 0 : item.getPrice()) * q;
                qtyByName.merge(name, q, Long::sum);
                revenueByName.merge(name, rev, Double::sum);
            }
        }

        return qtyByName.entrySet().stream()
                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                .limit(TOP_ITEMS_LIMIT)
                .map(e -> new AnalyticsSummaryResponse.TopItem(e.getKey(), e.getValue(), round2(revenueByName.getOrDefault(e.getKey(), 0.0))))
                .collect(Collectors.toList());
    }

    private double round2(double v) {
        return Math.round(v * 100.0) / 100.0;
    }
}
