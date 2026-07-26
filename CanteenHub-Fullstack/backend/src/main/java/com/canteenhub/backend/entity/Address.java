package com.canteenhub.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

@Entity
@Table(name = "addresses")
public class Address {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String label;

    @Column(length = 500)
    private String details;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    @JsonIgnore
    private AppUser user;

    public Address() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getLabel() { return label; }
    public void setLabel(String label) { this.label = label; }

    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }

    public AppUser getUser() { return user; }
    public void setUser(AppUser user) { this.user = user; }

    public static Builder builder() { return new Builder(); }

    public static class Builder {
        private final Address instance = new Address();

        public Builder label(String label) { instance.label = label; return this; }
        public Builder details(String details) { instance.details = details; return this; }
        public Builder user(AppUser user) { instance.user = user; return this; }

        public Address build() { return instance; }
    }
}
