package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PaymentRepository extends JpaRepository<Payment, String> {
    Optional<Payment> findByGatewayOrderId(String gatewayOrderId);
    List<Payment> findByOrderId(String orderId);
    List<Payment> findByUserIdOrderByCreatedAtDesc(Long userId);
}
