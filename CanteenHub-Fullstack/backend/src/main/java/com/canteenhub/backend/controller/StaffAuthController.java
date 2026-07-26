package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.AuthResponse;
import com.canteenhub.backend.dto.StaffLoginRequest;
import com.canteenhub.backend.dto.StaffProfileRequest;
import com.canteenhub.backend.entity.StaffUser;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.StaffAuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/staff")
public class StaffAuthController {

    private final StaffAuthService staffAuthService;

    public StaffAuthController(StaffAuthService staffAuthService) {
        this.staffAuthService = staffAuthService;
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody StaffLoginRequest req) {
        return ResponseEntity.ok(staffAuthService.login(req));
    }

    @GetMapping("/me")
    public ResponseEntity<?> me(@AuthenticationPrincipal AuthPrincipal principal) {
        StaffUser staff = staffAuthService.getById(principal.getId());
        return ResponseEntity.ok(staffAuthService.toDto(staff));
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@AuthenticationPrincipal AuthPrincipal principal,
                                            @RequestBody StaffProfileRequest req) {
        StaffUser staff = staffAuthService.updateProfile(principal.getId(), req);
        return ResponseEntity.ok(staffAuthService.toDto(staff));
    }

    @DeleteMapping("/account")
    public ResponseEntity<Void> deleteAccount(@AuthenticationPrincipal AuthPrincipal principal) {
        staffAuthService.deleteAccount(principal.getId());
        return ResponseEntity.noContent().build();
    }
}
