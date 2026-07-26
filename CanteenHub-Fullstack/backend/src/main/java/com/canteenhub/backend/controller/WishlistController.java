package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.WishlistRequest;
import com.canteenhub.backend.entity.WishlistItem;
import com.canteenhub.backend.security.AuthPrincipal;
import com.canteenhub.backend.service.WishlistService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/wishlist")
public class WishlistController {

    private final WishlistService wishlistService;

    public WishlistController(WishlistService wishlistService) {
        this.wishlistService = wishlistService;
    }

    @GetMapping
    public ResponseEntity<List<WishlistItem>> get(@AuthenticationPrincipal AuthPrincipal principal) {
        return ResponseEntity.ok(wishlistService.getForUser(Long.valueOf(principal.getId())));
    }

    @PostMapping("/toggle")
    public ResponseEntity<?> toggle(@AuthenticationPrincipal AuthPrincipal principal,
                                     @RequestBody WishlistRequest req) {
        return ResponseEntity.ok(wishlistService.toggle(Long.valueOf(principal.getId()), req));
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<Void> remove(@AuthenticationPrincipal AuthPrincipal principal,
                                        @PathVariable String itemId) {
        wishlistService.remove(Long.valueOf(principal.getId()), itemId);
        return ResponseEntity.noContent().build();
    }
}
