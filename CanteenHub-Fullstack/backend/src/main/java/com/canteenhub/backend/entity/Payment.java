package com.canteenhub.backend.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "payments")
public class Payment {

    @Id
    private String id;

    /** Order this payment belongs to. May be null until the order is placed. */
    private String orderId;

    @Column(nullable = false)
    private Long userId;

    @Column(nullable = false)
    private Double amount;

    private String currency = "INR";

    /** UPI, CARD, NETBANKING, WALLET, COD */
    private String method;

    private String gatewayOrderId;
    private String gatewayPaymentId;

    @Enumerated(EnumType.STRING)
    private PaymentStatus status;

    private Instant createdAt;
    private Instant updatedAt;

    public Payment() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getGatewayOrderId() { return gatewayOrderId; }
    public void setGatewayOrderId(String gatewayOrderId) { this.gatewayOrderId = gatewayOrderId; }

    public String getGatewayPaymentId() { return gatewayPaymentId; }
    public void setGatewayPaymentId(String gatewayPaymentId) { this.gatewayPaymentId = gatewayPaymentId; }

    public PaymentStatus getStatus() { return status; }
    public void setStatus(PaymentStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Payment instance = new Payment();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder orderId(String orderId) { instance.orderId = orderId; return this; }
        public Builder userId(Long userId) { instance.userId = userId; return this; }
        public Builder amount(Double amount) { instance.amount = amount; return this; }
        public Builder currency(String currency) { instance.currency = currency; return this; }
        public Builder method(String method) { instance.method = method; return this; }
        public Builder gatewayOrderId(String gatewayOrderId) { instance.gatewayOrderId = gatewayOrderId; return this; }
        public Builder gatewayPaymentId(String gatewayPaymentId) { instance.gatewayPaymentId = gatewayPaymentId; return this; }
        public Builder status(PaymentStatus status) { instance.status = status; return this; }
        public Builder createdAt(Instant createdAt) { instance.createdAt = createdAt; return this; }
        public Builder updatedAt(Instant updatedAt) { instance.updatedAt = updatedAt; return this; }

        public Payment build() { return instance; }
    }
}
