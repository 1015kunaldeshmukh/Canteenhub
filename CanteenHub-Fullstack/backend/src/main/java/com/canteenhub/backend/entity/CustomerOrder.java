package com.canteenhub.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class CustomerOrder {

    @Id
    private String id;

    @Column(nullable = false)
    private String token;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private AppUser user;

    private String vendorId;
    private String vendorName;

    private Double subtotal;
    private Double gst;
    private Double deliveryFee;
    private Double total;

    @Column(length = 500)
    private String address;

    private String paymentMethod;

    @Enumerated(EnumType.STRING)
    private OrderStatus status;

    private Instant placedAt;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<OrderItem> items = new ArrayList<>();

    public CustomerOrder() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }

    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public Double getSubtotal() { return subtotal; }
    public void setSubtotal(Double subtotal) { this.subtotal = subtotal; }

    public Double getGst() { return gst; }
    public void setGst(Double gst) { this.gst = gst; }

    public Double getDeliveryFee() { return deliveryFee; }
    public void setDeliveryFee(Double deliveryFee) { this.deliveryFee = deliveryFee; }

    public Double getTotal() { return total; }
    public void setTotal(Double total) { this.total = total; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public Instant getPlacedAt() { return placedAt; }
    public void setPlacedAt(Instant placedAt) { this.placedAt = placedAt; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final CustomerOrder instance = new CustomerOrder();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder token(String token) { instance.token = token; return this; }
        public Builder user(AppUser user) { instance.user = user; return this; }
        public Builder vendorId(String vendorId) { instance.vendorId = vendorId; return this; }
        public Builder vendorName(String vendorName) { instance.vendorName = vendorName; return this; }
        public Builder subtotal(Double subtotal) { instance.subtotal = subtotal; return this; }
        public Builder gst(Double gst) { instance.gst = gst; return this; }
        public Builder deliveryFee(Double deliveryFee) { instance.deliveryFee = deliveryFee; return this; }
        public Builder total(Double total) { instance.total = total; return this; }
        public Builder address(String address) { instance.address = address; return this; }
        public Builder paymentMethod(String paymentMethod) { instance.paymentMethod = paymentMethod; return this; }
        public Builder status(OrderStatus status) { instance.status = status; return this; }
        public Builder placedAt(Instant placedAt) { instance.placedAt = placedAt; return this; }

        public CustomerOrder build() { return instance; }
    }
}
