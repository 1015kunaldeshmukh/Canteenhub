package com.canteenhub.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "reviews")
public class Review {

    @Id
    private String id;

    private String vendorId;
    private String itemId;
    private String itemName;
    private String userName;
    private Integer rating;

    @Column(length = 2000)
    private String comment;

    private Instant createdAt;

    public Review() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }

    public Integer getRating() { return rating; }
    public void setRating(Integer rating) { this.rating = rating; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Review instance = new Review();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder vendorId(String vendorId) { instance.vendorId = vendorId; return this; }
        public Builder itemId(String itemId) { instance.itemId = itemId; return this; }
        public Builder itemName(String itemName) { instance.itemName = itemName; return this; }
        public Builder userName(String userName) { instance.userName = userName; return this; }
        public Builder rating(Integer rating) { instance.rating = rating; return this; }
        public Builder comment(String comment) { instance.comment = comment; return this; }
        public Builder createdAt(Instant createdAt) { instance.createdAt = createdAt; return this; }

        public Review build() { return instance; }
    }
}
