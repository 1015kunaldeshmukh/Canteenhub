package com.canteenhub.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "complaints")
public class Complaint {

    @Id
    private String id;

    private String name;
    private String email;
    private String category;
    private String orderId;

    @Column(length = 2000)
    private String description;

    @Enumerated(EnumType.STRING)
    private ComplaintStatus status;

    private Instant createdAt;

    public Complaint() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public ComplaintStatus getStatus() { return status; }
    public void setStatus(ComplaintStatus status) { this.status = status; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Complaint instance = new Complaint();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder category(String category) { instance.category = category; return this; }
        public Builder orderId(String orderId) { instance.orderId = orderId; return this; }
        public Builder description(String description) { instance.description = description; return this; }
        public Builder status(ComplaintStatus status) { instance.status = status; return this; }
        public Builder createdAt(Instant createdAt) { instance.createdAt = createdAt; return this; }

        public Complaint build() { return instance; }
    }
}
