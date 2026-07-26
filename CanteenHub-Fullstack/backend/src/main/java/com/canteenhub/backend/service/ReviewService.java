package com.canteenhub.backend.service;

import com.canteenhub.backend.dto.ReviewRequest;
import com.canteenhub.backend.entity.Review;
import com.canteenhub.backend.repository.ReviewRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@Transactional
public class ReviewService {

    private final ReviewRepository reviewRepository;

    public ReviewService(ReviewRepository reviewRepository) {
        this.reviewRepository = reviewRepository;
    }

    public Review add(ReviewRequest req) {
        String id = "rev-" + Long.toString(System.currentTimeMillis(), 36);
        Review review = Review.builder()
                .id(id)
                .vendorId(req.getVendorId())
                .itemId(req.getItemId())
                .itemName(req.getItemName())
                .userName(req.getUserName())
                .rating(req.getRating())
                .comment(req.getComment())
                .createdAt(Instant.now())
                .build();
        return reviewRepository.save(review);
    }

    @Transactional(readOnly = true)
    public List<Review> getForVendor(String vendorId) {
        return reviewRepository.findByVendorIdOrderByCreatedAtDesc(vendorId);
    }

    @Transactional(readOnly = true)
    public List<Review> getForItem(String itemId) {
        return reviewRepository.findByItemIdOrderByCreatedAtDesc(itemId);
    }

    @Transactional(readOnly = true)
    public Double averageRating(String vendorId, String itemId) {
        List<Review> list = (itemId != null && !itemId.isBlank())
                ? getForItem(itemId)
                : getForVendor(vendorId);
        if (list.isEmpty()) return null;
        double avg = list.stream().mapToInt(Review::getRating).average().orElse(0);
        return Math.round(avg * 10.0) / 10.0;
    }
}
