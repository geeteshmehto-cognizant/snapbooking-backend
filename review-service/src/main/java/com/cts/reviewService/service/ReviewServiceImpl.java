package com.cts.reviewService.service;


import com.cts.reviewService.dto.ReviewDto;
import com.cts.reviewService.entity.Review;
import com.cts.reviewService.repository.ReviewRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class ReviewServiceImpl implements ReviewService {

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ModelMapper modelMapper;

    // --- Existing method implementations ---

    @Override
    public ReviewDto createReview(ReviewDto reviewDto) {
        Review review = modelMapper.map(reviewDto, Review.class);
        Review savedReview = reviewRepository.save(review);
        return modelMapper.map(savedReview, ReviewDto.class);
    }

    @Override
    public List<ReviewDto> getAllReviews() {
        List<Review> reviews = reviewRepository.findAll();
        return reviews.stream()
                .map(review -> modelMapper.map(review, ReviewDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public ReviewDto getReviewById(UUID id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));
        return modelMapper.map(review, ReviewDto.class);
    }

    @Override
    public List<ReviewDto> getReviewsByPackageId(UUID packageId) {
        List<Review> reviews = reviewRepository.findByPackageId(packageId);
        return reviews.stream()
                .map(review -> modelMapper.map(review, ReviewDto.class))
                .collect(Collectors.toList());
    }

    @Override
    public ReviewDto updateReview(UUID id, ReviewDto reviewDto) {
        Review existingReview = reviewRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + id));

        existingReview.setPackageId(reviewDto.getPackageId());
        existingReview.setUserId(reviewDto.getUserId());
        existingReview.setUserName(reviewDto.getUserName());
        existingReview.setRating(reviewDto.getRating());
        existingReview.setComment(reviewDto.getComment());
        existingReview.setReviewDate(reviewDto.getReviewDate());
        existingReview.setAgentResponse(reviewDto.getAgentResponse());
        existingReview.setResponseDate(reviewDto.getResponseDate());

        Review updatedReview = reviewRepository.save(existingReview);
        return modelMapper.map(updatedReview, ReviewDto.class);
    }

    @Override
    public void deleteReview(UUID id) {
        if (!reviewRepository.existsById(id)) {
            throw new RuntimeException("Review not found with id: " + id);
        }
        reviewRepository.deleteById(id);
    }

    // --- NEW METHOD IMPLEMENTATION ---

    @Override
    public ReviewDto addAgentResponse(UUID reviewId, String agentResponse) {
        // 1. Find the existing review by its ID
        Review existingReview = reviewRepository.findById(reviewId)
                .orElseThrow(() -> new RuntimeException("Review not found with id: " + reviewId));

        // 2. Set the agent response and the current date
        existingReview.setAgentResponse(agentResponse);
        existingReview.setResponseDate(LocalDate.now());

        // 3. Save the updated review entity
        Review updatedReview = reviewRepository.save(existingReview);

        // 4. Map the updated entity back to a DTO and return it
        return modelMapper.map(updatedReview, ReviewDto.class);
    }
}

