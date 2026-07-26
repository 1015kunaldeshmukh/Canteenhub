package com.canteenhub.backend.entity;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "inventory_items")
public class InventoryItem {

    @Id
    private String id;

    @Column(nullable = false)
    private String vendorId;

    private String vendorName;

    @Column(nullable = false)
    private String itemName;

    /** e.g. kg, litre, pieces, packets */
    private String unit;

    @Column(nullable = false)
    private Double quantityAvailable;

    @Column(nullable = false)
    private Double reorderLevel;

    /** Optional link back to the menu item this ingredient/stock is used for */
    private String linkedMenuItemId;

    private Instant lastRestockedAt;
    private Instant updatedAt;

    public InventoryItem() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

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

    public Instant getLastRestockedAt() { return lastRestockedAt; }
    public void setLastRestockedAt(Instant lastRestockedAt) { this.lastRestockedAt = lastRestockedAt; }

    public Instant getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Instant updatedAt) { this.updatedAt = updatedAt; }

    public boolean isLowStock() {
        return quantityAvailable != null && reorderLevel != null && quantityAvailable <= reorderLevel;
    }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final InventoryItem instance = new InventoryItem();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder vendorId(String vendorId) { instance.vendorId = vendorId; return this; }
        public Builder vendorName(String vendorName) { instance.vendorName = vendorName; return this; }
        public Builder itemName(String itemName) { instance.itemName = itemName; return this; }
        public Builder unit(String unit) { instance.unit = unit; return this; }
        public Builder quantityAvailable(Double quantityAvailable) { instance.quantityAvailable = quantityAvailable; return this; }
        public Builder reorderLevel(Double reorderLevel) { instance.reorderLevel = reorderLevel; return this; }
        public Builder linkedMenuItemId(String linkedMenuItemId) { instance.linkedMenuItemId = linkedMenuItemId; return this; }
        public Builder lastRestockedAt(Instant lastRestockedAt) { instance.lastRestockedAt = lastRestockedAt; return this; }
        public Builder updatedAt(Instant updatedAt) { instance.updatedAt = updatedAt; return this; }

        public InventoryItem build() { return instance; }
    }
}
