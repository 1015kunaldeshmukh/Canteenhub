package com.canteenhub.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "menu_items")
public class MenuItem {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    private String category;

    @Column(nullable = false)
    private Double price;

    @Column(length = 1000)
    private String description;

    @Column(length = 1000)
    private String image;

    private boolean veg = true;
    private boolean bestseller = false;

    private Double rating;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "vendor_id")
    @JsonIgnore
    private Vendor vendor;

    public MenuItem() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public boolean isVeg() { return veg; }
    public void setVeg(boolean veg) { this.veg = veg; }

    public boolean isBestseller() { return bestseller; }
    public void setBestseller(boolean bestseller) { this.bestseller = bestseller; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Vendor getVendor() { return vendor; }
    public void setVendor(Vendor vendor) { this.vendor = vendor; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final MenuItem instance = new MenuItem();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder category(String category) { instance.category = category; return this; }
        public Builder price(Double price) { instance.price = price; return this; }
        public Builder description(String description) { instance.description = description; return this; }
        public Builder image(String image) { instance.image = image; return this; }
        public Builder veg(boolean veg) { instance.veg = veg; return this; }
        public Builder bestseller(boolean bestseller) { instance.bestseller = bestseller; return this; }
        public Builder rating(Double rating) { instance.rating = rating; return this; }
        public Builder vendor(Vendor vendor) { instance.vendor = vendor; return this; }

        public MenuItem build() { return instance; }
    }
}
