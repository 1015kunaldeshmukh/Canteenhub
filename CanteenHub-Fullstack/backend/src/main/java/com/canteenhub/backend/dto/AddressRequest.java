package com.canteenhub.backend.dto;

import jakarta.validation.constraints.NotBlank;

public class AddressRequest {
    @NotBlank
    private String label;

    @NotBlank
    private String details;

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
}
