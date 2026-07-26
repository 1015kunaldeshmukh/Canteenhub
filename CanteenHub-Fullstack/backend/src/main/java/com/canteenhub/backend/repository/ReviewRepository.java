package com.canteenhub.backend.repository;

import com.canteenhub.backend.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, String> {
    List<Review> findByVendorIdOrderByCreatedAtDesc(String vendorId);
    List<Review> findByItemIdOrderByCreatedAtDesc(String itemId);
}
