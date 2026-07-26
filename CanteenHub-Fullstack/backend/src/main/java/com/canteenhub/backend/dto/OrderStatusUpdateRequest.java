package com.canteenhub.backend.dto;

public class OrderStatusUpdateRequest {
    private String status; // PLACED, PREPARING, READY, COMPLETED

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
