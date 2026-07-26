package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.OrderItemRequest;
import com.canteenhub.backend.dto.PlaceOrderRequest;
import com.canteenhub.backend.entity.*;
import com.canteenhub.backend.exception.BadRequestException;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.AppUserRepository;
import com.canteenhub.backend.repository.CustomerOrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class OrderService {

    private final CustomerOrderRepository orderRepository;
    private final AppUserRepository userRepository;
    private final NotificationService notificationService;

    public OrderService(CustomerOrderRepository orderRepository, AppUserRepository userRepository,
                         NotificationService notificationService) {
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
        this.notificationService = notificationService;
    }

    public CustomerOrder placeOrder(Long userId, PlaceOrderRequest req) {
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        String id = "ORD-" + Long.toString(System.currentTimeMillis(), 36).toUpperCase();
        String token = "A-" + (10 + (int) (Math.random() * 89));

        CustomerOrder order = CustomerOrder.builder()
                .id(id)
                .token(token)
                .user(user)
                .vendorId(req.getVendorId())
                .vendorName(req.getVendorName())
                .subtotal(req.getSubtotal())
                .gst(req.getGst())
                .deliveryFee(req.getDeliveryFee())
                .total(req.getTotal())
                .address(req.getAddress())
                .paymentMethod(req.getPaymentMethod())
                .status(OrderStatus.PLACED)
                .placedAt(Instant.now())
                .build();

        List<OrderItem> items = req.getItems() == null ? List.of() : req.getItems().stream()
                .map(i -> toOrderItem(i, order))
                .collect(Collectors.toList());
        order.setItems(items);

        CustomerOrder saved = orderRepository.save(order);

        notificationService.notify(user, "Order " + token + " placed",
                req.getVendorName() + " · Your order has been placed successfully.",
                "/track/" + id);

        return saved;
    }

    private OrderItem toOrderItem(OrderItemRequest r, CustomerOrder order) {
        return OrderItem.builder()
                .menuItemId(r.getId())
                .name(r.getName())
                .price(r.getPrice())
                .quantity(r.getQuantity())
                .image(r.getImage())
                .veg(r.isVeg())
                .order(order)
                .build();
    }

    @Transactional(readOnly = true)
    public List<CustomerOrder> getUserOrders(Long userId) {
        return orderRepository.findByUserIdOrderByPlacedAtDesc(userId);
    }

    @Transactional(readOnly = true)
    public CustomerOrder getOrder(String id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Order not found: " + id));
    }

    @Transactional(readOnly = true)
    public List<CustomerOrder> getOrdersForVendor(String vendorId) {
        return orderRepository.findByVendorIdOrderByPlacedAtDesc(vendorId);
    }

    @Transactional(readOnly = true)
    public List<CustomerOrder> getAllOrders() {
        return orderRepository.findAllByOrderByPlacedAtDesc();
    }

    public CustomerOrder updateStatus(String orderId, String statusStr) {
        CustomerOrder order = getOrder(orderId);
        OrderStatus status;
        try {
            status = OrderStatus.valueOf(statusStr.trim().toUpperCase());
        } catch (Exception e) {
            throw new BadRequestException("Invalid status: " + statusStr);
        }
        order.setStatus(status);
        CustomerOrder saved = orderRepository.save(order);

        if (order.getUser() != null) {
            notificationService.notify(order.getUser(),
                    "Order " + order.getToken() + " · " + status.name(),
                    "Your order status is now " + status.name().toLowerCase() + ".",
                    "/track/" + orderId);
        }
        return saved;
    }
}
