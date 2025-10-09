package com.cts.ReviewService.service;

import com.cts.ReviewService.dto.ReviewRequestDTO;
import com.cts.ReviewService.dto.ReviewResponseDTO;
import com.cts.ReviewService.entity.Review;
import com.cts.ReviewService.exception.ReviewNotFoundException;
import com.cts.ReviewService.repository.ReviewRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReviewService {
    
    @Autowired
    private ReviewRepository reviewRepository;
    
    public ReviewResponseDTO createReview(ReviewRequestDTO requestDTO) {
        Review review = new Review(
            requestDTO.getUserId(),
            requestDTO.getPackageId(),
            requestDTO.getRating(),
            requestDTO.getComment()
        );
        
        Review savedReview = reviewRepository.save(review);
        return convertToResponseDTO(savedReview);
    }
    
    public ReviewResponseDTO updateReview(UUID reviewId, ReviewRequestDTO requestDTO) {
        Review review = reviewRepository.findById(reviewId)
            .orElseThrow(() -> new ReviewNotFoundException("Review not found with id: " + reviewId));
        
        review.setRating(requestDTO.getRating());
        review.setComment(requestDTO.getComment());
        
        Review updatedReview = reviewRepository.save(review);
        return convertToResponseDTO(updatedReview);
    }
    
    public void deleteReview(UUID reviewId) {
        if (!reviewRepository.existsById(reviewId)) {
            throw new ReviewNotFoundException("Review not found with id: " + reviewId);
        }
        reviewRepository.deleteById(reviewId);
    }
    
    public ReviewResponseDTO getReviewById(UUID reviewId) {
        Review review = reviewRepository.findById(reviewId)
            .orElseThrow(() -> new ReviewNotFoundException("Review not found with id: " + reviewId));
        return convertToResponseDTO(review);
    }
    
    public List<ReviewResponseDTO> getReviewsByPackageId(UUID packageId) {
        List<Review> reviews = reviewRepository.findByPackageId(packageId);
        return reviews.stream()
            .map(this::convertToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public List<ReviewResponseDTO> getReviewsByUserId(UUID userId) {
        List<Review> reviews = reviewRepository.findByUserId(userId);
        return reviews.stream()
            .map(this::convertToResponseDTO)
            .collect(Collectors.toList());
    }
    
    public Double getAverageRatingByPackageId(UUID packageId) {
        return reviewRepository.findAverageRatingByPackageId(packageId);
    }
    
    public Long getReviewCountByPackageId(UUID packageId) {
        return reviewRepository.countByPackageId(packageId);
    }
    
    private ReviewResponseDTO convertToResponseDTO(Review review) {
        return new ReviewResponseDTO(
            review.getReviewId(),
            review.getUserId(),
            review.getPackageId(),
            review.getRating(),
            review.getComment(),
            review.getTimestamp()
        );
    }
}