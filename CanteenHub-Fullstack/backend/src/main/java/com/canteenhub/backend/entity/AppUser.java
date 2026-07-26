package com.canteenhub.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "app_users")
public class AppUser {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    @JsonIgnore
    private String passwordHash;

    private String collegeId;
    private String phone;

    @Column(length = 1000)
    private String photoUrl;

    @OneToMany(mappedBy = "user", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.EAGER)
    private List<Address> addresses = new ArrayList<>();

    public AppUser() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }

    public String getCollegeId() { return collegeId; }
    public void setCollegeId(String collegeId) { this.collegeId = collegeId; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getPhotoUrl() { return photoUrl; }
    public void setPhotoUrl(String photoUrl) { this.photoUrl = photoUrl; }


    public List<Address> getAddresses() { return addresses; }
    public void setAddresses(List<Address> addresses) { this.addresses = addresses; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final AppUser instance = new AppUser();

        public Builder name(String name) { instance.name = name; return this; }
        public Builder email(String email) { instance.email = email; return this; }
        public Builder passwordHash(String passwordHash) { instance.passwordHash = passwordHash; return this; }
        public Builder collegeId(String collegeId) { instance.collegeId = collegeId; return this; }
        public Builder phone(String phone) { instance.phone = phone; return this; }
        public Builder photoUrl(String photoUrl) { instance.photoUrl = photoUrl; return this; }

        public AppUser build() { return instance; }
    }
}
