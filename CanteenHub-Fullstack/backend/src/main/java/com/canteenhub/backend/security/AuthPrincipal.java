package com.canteenhub.backend.security;

/** Lightweight principal built directly from JWT claims — no DB hit per request. */
public class AuthPrincipal {
    private final String id;      // AppUser id or StaffUser id, as string
    private final String email;
    private final String type;    // "USER" or "STAFF"
    private final String role;    // ROLE_USER, ROLE_ADMIN, ROLE_CANTEEN
    private final String vendorId; // only for STAFF/CANTEEN

    public AuthPrincipal(String id, String email, String type, String role, String vendorId) {
        this.id = id;
        this.email = email;
        this.type = type;
        this.role = role;
        this.vendorId = vendorId;
    }

    public String getId() { return id; }
    public String getEmail() { return email; }
    public String getType() { return type; }
    public String getRole() { return role; }
    public String getVendorId() { return vendorId; }
}
