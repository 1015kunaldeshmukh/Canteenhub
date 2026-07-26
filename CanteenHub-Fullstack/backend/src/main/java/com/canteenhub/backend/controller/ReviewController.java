package com.canteenhub.backend.controller;

import com.canteenhub.backend.dto.ReviewRequest;
import com.canteenhub.backend.entity.Review;
import com.canteenhub.backend.service.ReviewService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/reviews")
public class ReviewController {

    private final ReviewService reviewService;

    public ReviewController(ReviewService reviewService) {
        this.reviewService = reviewService;
    }

    @PostMapping
    public ResponseEntity<Review> add(@RequestBody ReviewRequest req) {
        return ResponseEntity.ok(reviewService.add(req));
    }

    @GetMapping("/vendor/{vendorId}")
    public ResponseEntity<List<Review>> getForVendor(@PathVariable String vendorId) {
        return ResponseEntity.ok(reviewService.getForVendor(vendorId));
    }

    @GetMapping("/item/{itemId}")
    public ResponseEntity<List<Review>> getForItem(@PathVariable String itemId) {
        return ResponseEntity.ok(reviewService.getForItem(itemId));
    }

    @GetMapping("/vendor/{vendorId}/average")
    public ResponseEntity<Map<String, Double>> average(@PathVariable String vendorId,
                                                          @RequestParam(required = false) String itemId) {
        Double avg = reviewService.averageRating(vendorId, itemId);
        Map<String, Double> body = new java.util.HashMap<>();
        body.put("average", avg);
        return ResponseEntity.ok(body);
    }
}
