package com.canteenhub.backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "wishlist_items", uniqueConstraints = @UniqueConstraint(columnNames = {"user_id", "itemId"}))
public class WishlistItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String itemId;
    private String name;
    private Double price;
    private String image;
    private boolean veg;
    private String vendorId;
    private String vendorName;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private AppUser user;

    public WishlistItem() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public boolean isVeg() { return veg; }
    public void setVeg(boolean veg) { this.veg = veg; }

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final WishlistItem instance = new WishlistItem();

        public Builder itemId(String itemId) { instance.itemId = itemId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder price(Double price) { instance.price = price; return this; }
        public Builder image(String image) { instance.image = image; return this; }
        public Builder veg(boolean veg) { instance.veg = veg; return this; }
        public Builder vendorId(String vendorId) { instance.vendorId = vendorId; return this; }
        public Builder vendorName(String vendorName) { instance.vendorName = vendorName; return this; }
        public Builder user(AppUser user) { instance.user = user; return this; }

        public WishlistItem build() { return instance; }
    }
}
