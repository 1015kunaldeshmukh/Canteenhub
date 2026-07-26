package com.canteenhub.backend.dto;

public class InventoryItemRequest {
    private String vendorId;
    private String vendorName;
    private String itemName;
    private String unit;
    private Double quantityAvailable;
    private Double reorderLevel;
    private String linkedMenuItemId;

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public Double getQuantityAvailable() { return quantityAvailable; }
    public void setQuantityAvailable(Double quantityAvailable) { this.quantityAvailable = quantityAvailable; }

    public Double getReorderLevel() { return reorderLevel; }
    public void setReorderLevel(Double reorderLevel) { this.reorderLevel = reorderLevel; }

    public String getLinkedMenuItemId() { return linkedMenuItemId; }
    public void setLinkedMenuItemId(String linkedMenuItemId) { this.linkedMenuItemId = linkedMenuItemId; }
}
