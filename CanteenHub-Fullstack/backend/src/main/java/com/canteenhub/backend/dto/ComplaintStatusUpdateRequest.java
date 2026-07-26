package com.canteenhub.backend.dto;

public class ComplaintStatusUpdateRequest {
    private String status; // OPEN, IN_PROGRESS, RESOLVED

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
