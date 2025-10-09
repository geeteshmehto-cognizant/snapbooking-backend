package com.cts.ReviewService.controller;

import com.cts.ReviewService.dto.ReviewRequestDTO;
import com.cts.ReviewService.dto.ReviewResponseDTO;
import com.cts.ReviewService.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/review-api/reviews")
@CrossOrigin(origins = "*")
public class ReviewController {
    
    @Autowired
    private ReviewService reviewService;
    
    @PostMapping("/create")
    public ResponseEntity<ReviewResponseDTO> createReview(@Valid @RequestBody ReviewRequestDTO requestDTO) {
        ReviewResponseDTO response = reviewService.createReview(requestDTO);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
    
    @PutMapping("/{id}")

    public ResponseEntity<ReviewResponseDTO> updateReview(
            @PathVariable UUID id, 
            @Valid @RequestBody ReviewRequestDTO requestDTO) {
        ReviewResponseDTO response = reviewService.updateReview(id, requestDTO);
        return ResponseEntity.ok(response);
    }
    
    @DeleteMapping("/{id}")

    public ResponseEntity<Map<String, String>> deleteReview(@PathVariable UUID id) {
        reviewService.deleteReview(id);
        return ResponseEntity.ok(Map.of("message", "Review deleted successfully"));
    }
    
    @GetMapping("/{id}")

    public ResponseEntity<ReviewResponseDTO> getReviewById(@PathVariable UUID id) {
        ReviewResponseDTO response = reviewService.getReviewById(id);
        return ResponseEntity.ok(response);
    }
    
    @GetMapping("/package/{packageId}")

    public ResponseEntity<List<ReviewResponseDTO>> getReviewsByPackageId(@PathVariable UUID packageId) {
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByPackageId(packageId);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/user/{userId}")

    public ResponseEntity<List<ReviewResponseDTO>> getReviewsByUserId(@PathVariable UUID userId) {
        List<ReviewResponseDTO> reviews = reviewService.getReviewsByUserId(userId);
        return ResponseEntity.ok(reviews);
    }
    
    @GetMapping("/package/{packageId}/average-rating")

    public ResponseEntity<Map<String, Object>> getAverageRating(@PathVariable UUID packageId) {
        Double averageRating = reviewService.getAverageRatingByPackageId(packageId);
        Long reviewCount = reviewService.getReviewCountByPackageId(packageId);
        
        return ResponseEntity.ok(Map.of(
            "packageId", packageId,
            "averageRating", averageRating != null ? averageRating : 0.0,
            "totalReviews", reviewCount
        ));
    }
}