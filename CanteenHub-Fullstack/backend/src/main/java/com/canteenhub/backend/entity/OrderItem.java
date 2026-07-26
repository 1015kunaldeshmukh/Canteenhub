package com.canteenhub.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "order_items")
public class OrderItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String menuItemId;
    private String name;
    private Double price;
    private Integer quantity;
    private String image;
    private boolean veg;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id")
    @JsonIgnore
    private CustomerOrder order;

    public OrderItem() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMenuItemId() { return menuItemId; }
    public void setMenuItemId(String menuItemId) { this.menuItemId = menuItemId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public Double getPrice() { return price; }
    public void setPrice(Double price) { this.price = price; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public String getImage() { return image; }
    public void setImage(String image) { this.image = image; }

    public boolean isVeg() { return veg; }
    public void setVeg(boolean veg) { this.veg = veg; }

    public CustomerOrder getOrder() { return order; }
    public void setOrder(CustomerOrder order) { this.order = order; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final OrderItem instance = new OrderItem();

        public Builder menuItemId(String menuItemId) { instance.menuItemId = menuItemId; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder price(Double price) { instance.price = price; return this; }
        public Builder quantity(Integer quantity) { instance.quantity = quantity; return this; }
        public Builder image(String image) { instance.image = image; return this; }
        public Builder veg(boolean veg) { instance.veg = veg; return this; }
        public Builder order(CustomerOrder order) { instance.order = order; return this; }

        public OrderItem build() { return instance; }
    }
}
