package com.canteenhub.backend.dto;

public class PaymentOrderResponse {
    private String paymentId;
    private String gatewayOrderId;
    private Double amount;
    private String currency;
    private String keyId;
    private String status;

    public PaymentOrderResponse() {
    }

    public PaymentOrderResponse(String paymentId, String gatewayOrderId, Double amount, String currency,
                                 String keyId, String status) {
        this.paymentId = paymentId;
        this.gatewayOrderId = gatewayOrderId;
        this.amount = amount;
        this.currency = currency;
        this.keyId = keyId;
        this.status = status;
    }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getGatewayOrderId() { return gatewayOrderId; }
    public void setGatewayOrderId(String gatewayOrderId) { this.gatewayOrderId = gatewayOrderId; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getKeyId() { return keyId; }
    public void setKeyId(String keyId) { this.keyId = keyId; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
