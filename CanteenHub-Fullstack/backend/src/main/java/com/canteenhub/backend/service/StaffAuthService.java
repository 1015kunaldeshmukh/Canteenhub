package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.AuthResponse;
import com.canteenhub.backend.dto.StaffLoginRequest;
import com.canteenhub.backend.dto.StaffProfileRequest;
import com.canteenhub.backend.entity.StaffRole;
import com.canteenhub.backend.entity.StaffUser;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.StaffUserRepository;
import com.canteenhub.backend.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class StaffAuthService {

    private final StaffUserRepository staffUserRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public StaffAuthService(StaffUserRepository staffUserRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.staffUserRepository = staffUserRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse login(StaffLoginRequest req) {
        StaffRole role;
        try {
            role = StaffRole.valueOf(req.getRole().trim().toUpperCase());
        } catch (Exception e) {
            throw new BadCredentialsException("Invalid role");
        }

        StaffUser staff = staffUserRepository.findByEmailIgnoreCase(req.getEmail())
                .orElseThrow(() -> new BadCredentialsException(
                        role == StaffRole.ADMIN
                                ? "No admin account found for this email."
                                : "No canteen account found for this email."));

        if (staff.getRole() != role || !passwordEncoder.matches(req.getPassword(), staff.getPasswordHash())) {
            throw new BadCredentialsException("Incorrect password. Please try again.");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("uid", staff.getId());
        claims.put("type", "STAFF");
        claims.put("role", role == StaffRole.ADMIN ? "ROLE_ADMIN" : "ROLE_CANTEEN");
        if (staff.getVendorId() != null) claims.put("vendorId", staff.getVendorId());

        String token = jwtService.generateToken(staff.getEmail(), claims);

        return new AuthResponse(token, toDto(staff));
    }

    @Transactional(readOnly = true)
    public StaffUser getById(String id) {
        return staffUserRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Staff account not found"));
    }

    @Transactional
    public StaffUser updateProfile(String id, StaffProfileRequest req) {
        StaffUser staff = getById(id);
        if (req.getName() != null) staff.setName(req.getName());
        if (req.getPhone() != null) staff.setPhone(req.getPhone());
        if (req.getPhotoUrl() != null) staff.setPhotoUrl(req.getPhotoUrl());
        return staffUserRepository.save(staff);
    }

    @Transactional
    public void deleteAccount(String id) {
        if (!staffUserRepository.existsById(id)) {
            throw new ResourceNotFoundException("Staff account not found");
        }
        staffUserRepository.deleteById(id);
    }

    public Map<String, Object> toDto(StaffUser staff) {
        Map<String, Object> dto = new HashMap<>();
        dto.put("id", staff.getId());
        dto.put("name", staff.getName());
        dto.put("email", staff.getEmail());
        dto.put("role", staff.getRole().name().toLowerCase());
        dto.put("vendorId", staff.getVendorId());
        dto.put("vendorName", staff.getVendorName());
        dto.put("phone", staff.getPhone());
        dto.put("photoUrl", staff.getPhotoUrl());
        return dto;
    }
}
