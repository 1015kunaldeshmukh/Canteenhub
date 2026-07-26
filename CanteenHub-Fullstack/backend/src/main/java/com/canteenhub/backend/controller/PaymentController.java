package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.CreatePaymentOrderRequest;
import com.canteenhub.backend.dto.PaymentOrderResponse;
import com.canteenhub.backend.dto.VerifyPaymentRequest;
import com.canteenhub.backend.entity.Payment;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.PaymentService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/create-order")
    public ResponseEntity<PaymentOrderResponse> createOrder(@AuthenticationPrincipal AuthPrincipal principal,
                                                              @RequestBody CreatePaymentOrderRequest req) {
        return ResponseEntity.ok(paymentService.createOrder(Long.valueOf(principal.getId()), req));
    }

    @PostMapping("/verify")
    public ResponseEntity<Payment> verify(@AuthenticationPrincipal AuthPrincipal principal,
                                           @RequestBody VerifyPaymentRequest req) {
        return ResponseEntity.ok(paymentService.verifyPayment(Long.valueOf(principal.getId()), req));
    }

    @GetMapping("/order/{orderId}")
    public ResponseEntity<List<Payment>> getForOrder(@PathVariable String orderId) {
        return ResponseEntity.ok(paymentService.getForOrder(orderId));
    }

    @GetMapping("/my")
    public ResponseEntity<List<Payment>> getMyPayments(@AuthenticationPrincipal AuthPrincipal principal) {
        return ResponseEntity.ok(paymentService.getForUser(Long.valueOf(principal.getId())));
    }
}
