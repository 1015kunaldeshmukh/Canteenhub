package com.canteenhub.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "staff_users")
public class StaffUser {

    @Id
    private String id;

    private String name;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    @JsonIgnore
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private StaffRole role;

    private String vendorId;
    private String vendorName;

    private String phone;

    @Column(length = 1000)
    private String photoUrl;

    public StaffUser() {
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public StaffRole getRole() { return role; }
    public void setRole(StaffRole role) { this.role = role; }

    public String getVendorId() { return vendorId; }
    public void setVendorId(String vendorId) { this.vendorId = vendorId; }

    public String getVendorName() { return vendorName; }
    public void setVendorName(String vendorName) { this.vendorName = vendorName; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final StaffUser instance = new StaffUser();

        public Builder id(String id) { instance.id = id; return this; }
        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder passwordHash(String passwordHash) { instance.passwordHash = passwordHash; return this; }
        public Builder role(StaffRole role) { instance.role = role; return this; }
        public Builder vendorId(String vendorId) { instance.vendorId = vendorId; return this; }
        public Builder vendorName(String vendorName) { instance.vendorName = vendorName; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder photoUrl(String photoUrl) { instance.photoUrl = photoUrl; return this; }

        public StaffUser build() { return instance; }
    }
}
