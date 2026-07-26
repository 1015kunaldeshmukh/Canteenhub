package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.WishlistRequest;
import com.canteenhub.backend.entity.AppUser;
import com.canteenhub.backend.entity.WishlistItem;
import com.canteenhub.backend.exception.ResourceNotFoundException;
import com.canteenhub.backend.repository.AppUserRepository;
import com.canteenhub.backend.repository.WishlistItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class WishlistService {

    private final WishlistItemRepository wishlistItemRepository;
    private final AppUserRepository userRepository;

    public WishlistService(WishlistItemRepository wishlistItemRepository, AppUserRepository userRepository) {
        this.wishlistItemRepository = wishlistItemRepository;
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<WishlistItem> getForUser(Long userId) {
        return wishlistItemRepository.findByUserId(userId);
    }

    public Object toggle(Long userId, WishlistRequest req) {
        Optional<WishlistItem> existing = wishlistItemRepository.findByUserIdAndItemId(userId, req.getItemId());
        if (existing.isPresent()) {
            wishlistItemRepository.delete(existing.get());
            return java.util.Map.of("wishlisted", false);
        }
        AppUser user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        WishlistItem item = WishlistItem.builder()
                .itemId(req.getItemId())
                .name(req.getName())
                .price(req.getPrice())
                .image(req.getImage())
                .veg(req.isVeg())
                .vendorId(req.getVendorId())
                .vendorName(req.getVendorName())
                .user(user)
                .build();
        wishlistItemRepository.save(item);
        return java.util.Map.of("wishlisted", true);
    }

    public void remove(Long userId, String itemId) {
        wishlistItemRepository.deleteByUserIdAndItemId(userId, itemId);
    }
}
