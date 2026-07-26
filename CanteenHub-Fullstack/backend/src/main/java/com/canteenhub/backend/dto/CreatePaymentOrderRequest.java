package com.canteenhub.backend.dto;

public class CreatePaymentOrderRequest {
    private Double amount;
    private String method;
    private String orderId;

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }
}
