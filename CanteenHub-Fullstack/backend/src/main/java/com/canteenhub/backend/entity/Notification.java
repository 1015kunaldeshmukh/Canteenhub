package com.canteenhub.backend.entity;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "notifications")
public class Notification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id")
    private AppUser user;

    private String title;

    @Column(length = 1000)
    private String message;

    private String link;

    @Column(name = "is_read")
    private boolean isRead;

    @Column(name = "created_at")
    private Instant createdAt;

    public Notification() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public AppUser getUser() {
        return user;
    }

    public void setUser(AppUser user) {
        this.user = user;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getLink() {
        return link;
    }

    public void setLink(String link) {
        this.link = link;
    }

    public boolean isRead() {
        return isRead;
    }

    public void setRead(boolean read) {
        this.isRead = read;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private final Notification instance = new Notification();

        public Builder user(AppUser user) {
            instance.user = user;
            return this;
        }

        public Builder title(String title) {
            instance.title = title;
            return this;
        }

        public Builder message(String message) {
            instance.message = message;
            return this;
        }

        public Builder link(String link) {
            instance.link = link;
            return this;
        }

        public Builder read(boolean read) {
            instance.isRead = read;
            return this;
        }

        public Builder createdAt(Instant createdAt) {
            instance.createdAt = createdAt;
            return this;
        }

        public Notification build() {
            return instance;
        }
    }
}
