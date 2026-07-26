package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.*;
import com.canteenhub.backend.entity.AppUser;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/signup")
    public ResponseEntity<AuthResponse> signup(@Valid @RequestBody SignupRequest req) {
        return ResponseEntity.ok(authService.signup(req));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest req) {
        return ResponseEntity.ok(authService.login(req));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(@AuthenticationPrincipal AuthPrincipal principal) {
        AppUser user = authService.getById(Long.valueOf(principal.getId()));
        return ResponseEntity.ok(authService.toDto(user));
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@AuthenticationPrincipal AuthPrincipal principal,
                                            @RequestBody UpdateProfileRequest req) {
        AppUser user = authService.updateProfile(Long.valueOf(principal.getId()), req);
        return ResponseEntity.ok(authService.toDto(user));
    }

    @PostMapping("/addresses")
    public ResponseEntity<?> addAddress(@AuthenticationPrincipal AuthPrincipal principal,
                                         @Valid @RequestBody AddressRequest req) {
        AppUser user = authService.addAddress(Long.valueOf(principal.getId()), req);
        return ResponseEntity.ok(authService.toDto(user));
    }

    @DeleteMapping("/addresses/{addressId}")
    public ResponseEntity<?> removeAddress(@AuthenticationPrincipal AuthPrincipal principal,
                                            @PathVariable Long addressId) {
        AppUser user = authService.removeAddress(Long.valueOf(principal.getId()), addressId);
        return ResponseEntity.ok(authService.toDto(user));
    }

    @DeleteMapping("/account")
    public ResponseEntity<Void> deleteAccount(@AuthenticationPrincipal AuthPrincipal principal) {
        authService.deleteAccount(Long.valueOf(principal.getId()));
        return ResponseEntity.noContent().build();
    }
}
