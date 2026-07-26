package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.*;
import com.canteenhub.backend.entity.Address;
import com.canteenhub.backend.entity.AppUser;
import com.canteenhub.backend.exception.BadRequestException;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.AppUserRepository;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.security.JwtService;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashMap;
import java.util.Map;

@Service
public class AuthService {

    private final AppUserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(AppUserRepository userRepository,
                        PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Transactional
    public AuthResponse signup(SignupRequest req) {
        if (userRepository.existsByEmailIgnoreCase(req.getEmail())) {
            throw new BadRequestException("An account with this email already exists");
        }
        AppUser user = AppUser.builder()
                .name(req.getName())
                .email(req.getEmail())
                .passwordHash(passwordEncoder.encode(req.getPassword()))
                .collegeId(req.getCollegeId())
                .build();
        user.getAddresses().add(Address.builder()
                .label("Hostel Room")
                .details("Add your hostel / room details")
                .user(user)
                .build());
        userRepository.save(user);
        return new AuthResponse(generateToken(user), toDto(user));
    }

    @Transactional(readOnly = true)
    public AuthResponse login(LoginRequest req) {
        AppUser user = userRepository.findByEmailIgnoreCase(req.getEmail())
                .orElseThrow(() -> new BadCredentialsException("Invalid email or password"));
        if (!passwordEncoder.matches(req.getPassword(), user.getPasswordHash())) {
            throw new BadCredentialsException("Invalid email or password");
        }
        return new AuthResponse(generateToken(user), toDto(user));
    }

    @Transactional(readOnly = true)
    public AppUser getById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Transactional
    public AppUser updateProfile(Long id, UpdateProfileRequest req) {
        AppUser user = getById(id);
        if (req.getName() != null) user.setName(req.getName());
        if (req.getPhone() != null) user.setPhone(req.getPhone());
        if (req.getCollegeId() != null) user.setCollegeId(req.getCollegeId());
        if (req.getPhotoUrl() != null) user.setPhotoUrl(req.getPhotoUrl());
        return userRepository.save(user);
    }

    @Transactional
    public void deleteAccount(Long id) {
        if (!userRepository.existsById(id)) {
            throw new ResourceNotFoundException("User not found");
        }
        userRepository.deleteById(id);
    }

    @Transactional
    public AppUser addAddress(Long id, AddressRequest req) {
        AppUser user = getById(id);
        user.getAddresses().add(Address.builder()
                .label(req.getLabel())
                .details(req.getDetails())
                .user(user)
                .build());
        return userRepository.save(user);
    }

    @Transactional
    public AppUser removeAddress(Long id, Long addressId) {
        AppUser user = getById(id);
        user.getAddresses().removeIf(a -> a.getId().equals(addressId));
        return userRepository.save(user);
    }

    private String generateToken(AppUser user) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("uid", String.valueOf(user.getId()));
        claims.put("type", "USER");
        claims.put("role", "ROLE_USER");
        return jwtService.generateToken(user.getEmail(), claims);
    }

    public Map<String, Object> toDto(AppUser user) {
        Map<String, Object> dto = new HashMap<>();
        dto.put("id", user.getId());
        dto.put("name", user.getName());
        dto.put("email", user.getEmail());
        dto.put("collegeId", user.getCollegeId());
        dto.put("phone", user.getPhone());
        dto.put("photoUrl", user.getPhotoUrl());
        dto.put("addresses", user.getAddresses());
        return dto;
    }
}
