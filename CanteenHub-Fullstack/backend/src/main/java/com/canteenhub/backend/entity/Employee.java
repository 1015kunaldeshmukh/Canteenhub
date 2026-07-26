package com.canteenhub.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    private String id;

    private String name;
    private String email;
    private String phone;
    private String designation;
    private String vendorId;
    private String vendorName;
    private Instant joinedAt;
    private String addedBy;

    public Employee() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getDesignation() { return designation; }
    public void setDesignation(String designation) { this.designation = designation; }

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public Instant getJoinedAt() { return joinedAt; }
    public void setJoinedAt(Instant joinedAt) { this.joinedAt = joinedAt; }

    public String getAddedBy() { return addedBy; }
    public void setAddedBy(String addedBy) { this.addedBy = addedBy; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Employee instance = new Employee();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder designation(String designation) { instance.designation = designation; return this; }
        public Builder vendorId(String vendorId) { instance.vendorId = vendorId; return this; }
        public Builder vendorName(String vendorName) { instance.vendorName = vendorName; return this; }
        public Builder joinedAt(Instant joinedAt) { instance.joinedAt = joinedAt; return this; }
        public Builder addedBy(String addedBy) { instance.addedBy = addedBy; return this; }

        public Employee build() { return instance; }
    }
}
