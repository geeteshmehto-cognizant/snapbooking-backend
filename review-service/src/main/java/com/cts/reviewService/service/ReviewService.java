package com.cts.reviewService.service;


import com.cts.reviewService.dto.ReviewDto;

import java.util.List;
import java.util.UUID;

/**
 * Service interface for managing reviews.
 * Method signatures are updated to use UUID for ID parameters.
 */
public interface ReviewService {

    ReviewDto createReview(ReviewDto reviewDto);

    List<ReviewDto> getAllReviews();

    ReviewDto getReviewById(UUID id);

    List<ReviewDto> getReviewsByPackageId(UUID packageId);

    ReviewDto updateReview(UUID id, ReviewDto reviewDto);

    void deleteReview(UUID id);

    ReviewDto addAgentResponse(UUID reviewId, String agentResponse);
}

