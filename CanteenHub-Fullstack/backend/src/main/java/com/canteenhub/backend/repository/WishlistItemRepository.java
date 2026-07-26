package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.WishlistItem;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;

public interface WishlistItemRepository extends JpaRepository<WishlistItem, Long> {
    List<WishlistItem> findByUserId(Long userId);
    Optional<WishlistItem> findByUserIdAndItemId(Long userId, String itemId);
    void deleteByUserIdAndItemId(Long userId, String itemId);
}
