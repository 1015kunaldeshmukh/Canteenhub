package com.canteenhub.backend.entity;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "vendors")
public class Vendor {

    @Id
    private String id;

    @Column(nullable = false)
    private String name;

    private String tagline;

    /** Comma-separated list of cuisines, e.g. "South Indian,Breakfast,Beverages" */
    @Column(length = 500)
    private String cuisines;

    private Double rating;
    private Integer ratingCount;
    private Integer deliveryTime;
    private Integer costForTwo;
    private String location;

    @Column(length = 1000)
    private String banner;

    private String logo;
    private String offer;

    private boolean isPromoted = false;

    @OneToMany(mappedBy = "vendor", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<MenuItem> items = new ArrayList<>();

    public Vendor() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getTagline() { return tagline; }
    public void setTagline(String tagline) { this.tagline = tagline; }

    public String getCuisines() { return cuisines; }
    public void setCuisines(String cuisines) { this.cuisines = cuisines; }

    public Double getRating() { return rating; }
    public void setRating(Double rating) { this.rating = rating; }

    public Integer getRatingCount() { return ratingCount; }
    public void setRatingCount(Integer ratingCount) { this.ratingCount = ratingCount; }

    public Integer getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(Integer deliveryTime) { this.deliveryTime = deliveryTime; }

    public Integer getCostForTwo() { return costForTwo; }
    public void setCostForTwo(Integer costForTwo) { this.costForTwo = costForTwo; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getBanner() { return banner; }
    public void setBanner(String banner) { this.banner = banner; }

    public String getLogo() { return logo; }
    public void setLogo(String logo) { this.logo = logo; }

    public String getOffer() { return offer; }
    public void setOffer(String offer) { this.offer = offer; }

    public boolean isPromoted() { return isPromoted; }
    public void setPromoted(boolean promoted) { isPromoted = promoted; }

    public List<MenuItem> getItems() { return items; }
    public void setItems(List<MenuItem> items) { this.items = items; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Vendor instance = new Vendor();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder tagline(String tagline) { instance.tagline = tagline; return this; }
        public Builder cuisines(String cuisines) { instance.cuisines = cuisines; return this; }
        public Builder rating(Double rating) { instance.rating = rating; return this; }
        public Builder ratingCount(Integer ratingCount) { instance.ratingCount = ratingCount; return this; }
        public Builder deliveryTime(Integer deliveryTime) { instance.deliveryTime = deliveryTime; return this; }
        public Builder costForTwo(Integer costForTwo) { instance.costForTwo = costForTwo; return this; }
        public Builder location(String location) { instance.location = location; return this; }
        public Builder banner(String banner) { instance.banner = banner; return this; }
        public Builder logo(String logo) { instance.logo = logo; return this; }
        public Builder offer(String offer) { instance.offer = offer; return this; }
        public Builder isPromoted(boolean isPromoted) { instance.isPromoted = isPromoted; return this; }

        public Vendor build() { return instance; }
    }
}
