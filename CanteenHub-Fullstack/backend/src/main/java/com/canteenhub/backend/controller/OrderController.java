package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.OrderStatusUpdateRequest;
import com.canteenhub.backend.dto.PlaceOrderRequest;
import com.canteenhub.backend.entity.CustomerOrder;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<CustomerOrder> placeOrder(@AuthenticationPrincipal AuthPrincipal principal,
                                                      @RequestBody PlaceOrderRequest req) {
        return ResponseEntity.ok(orderService.placeOrder(Long.valueOf(principal.getId()), req));
    }

    @GetMapping
    public ResponseEntity<List<CustomerOrder>> getMyOrders(@AuthenticationPrincipal AuthPrincipal principal) {
        return ResponseEntity.ok(orderService.getUserOrders(Long.valueOf(principal.getId())));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CustomerOrder> getOrder(@PathVariable String id) {
        return ResponseEntity.ok(orderService.getOrder(id));
    }

    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<CustomerOrder>> getOrdersForVendor(@PathVariable String vendorId) {
        return ResponseEntity.ok(orderService.getOrdersForVendor(vendorId));
    }

    @GetMapping("/admin/all")
    public ResponseEntity<List<CustomerOrder>> getAllOrders() {
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<CustomerOrder> updateStatus(@PathVariable String id,
                                                        @RequestBody OrderStatusUpdateRequest req) {
        return ResponseEntity.ok(orderService.updateStatus(id, req.getStatus()));
    }
}
