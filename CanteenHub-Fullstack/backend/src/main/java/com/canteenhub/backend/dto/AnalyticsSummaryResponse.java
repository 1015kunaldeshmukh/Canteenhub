package com.canteenhub.backend.dto;

import java.util.List;
import java.util.Map;

public class AnalyticsSummaryResponse {
    private double totalRevenue;
    private long totalOrders;
    private double averageOrderValue;
    private Map<String, Long> ordersByStatus;
    private List<DailyRevenuePoint> revenueByDay;
    private List<TopItem> topItems;
    private Map<String, Double> revenueByVendor;
    private Map<String, Long> vegVsNonVeg;

    public double getTotalRevenue() { return totalRevenue; }
    public void setTotalRevenue(double totalRevenue) { this.totalRevenue = totalRevenue; }

    public long getTotalOrders() { return totalOrders; }
    public void setTotalOrders(long totalOrders) { this.totalOrders = totalOrders; }

    public double getAverageOrderValue() { return averageOrderValue; }
    public void setAverageOrderValue(double averageOrderValue) { this.averageOrderValue = averageOrderValue; }

    public Map<String, Long> getOrdersByStatus() { return ordersByStatus; }
    public void setOrdersByStatus(Map<String, Long> ordersByStatus) { this.ordersByStatus = ordersByStatus; }

    public List<DailyRevenuePoint> getRevenueByDay() { return revenueByDay; }
    public void setRevenueByDay(List<DailyRevenuePoint> revenueByDay) { this.revenueByDay = revenueByDay; }

    public List<TopItem> getTopItems() { return topItems; }
    public void setTopItems(List<TopItem> topItems) { this.topItems = topItems; }

    public Map<String, Double> getRevenueByVendor() { return revenueByVendor; }
    public void setRevenueByVendor(Map<String, Double> revenueByVendor) { this.revenueByVendor = revenueByVendor; }

    public Map<String, Long> getVegVsNonVeg() { return vegVsNonVeg; }
    public void setVegVsNonVeg(Map<String, Long> vegVsNonVeg) { this.vegVsNonVeg = vegVsNonVeg; }

    public static class DailyRevenuePoint {
        private String date;
        private double revenue;
        private long orders;

        public DailyRevenuePoint() {}
        public DailyRevenuePoint(String date, double revenue, long orders) {
            this.date = date; this.revenue = revenue; this.orders = orders;
        }
        public String getDate() { return date; }
        public void setDate(String date) { this.date = date; }
        public double getRevenue() { return revenue; }
        public void setRevenue(double revenue) { this.revenue = revenue; }
        public long getOrders() { return orders; }
        public void setOrders(long orders) { this.orders = orders; }
    }

    public static class TopItem {
        private String name;
        private long quantitySold;
        private double revenue;

        public TopItem() {}
        public TopItem(String name, long quantitySold, double revenue) {
            this.name = name; this.quantitySold = quantitySold; this.revenue = revenue;
        }
        public String getName() { return name; }
        public void setName(String name) { this.name = name; }
        public long getQuantitySold() { return quantitySold; }
        public void setQuantitySold(long quantitySold) { this.quantitySold = quantitySold; }
        public double getRevenue() { return revenue; }
        public void setRevenue(double revenue) { this.revenue = revenue; }
    }
}
