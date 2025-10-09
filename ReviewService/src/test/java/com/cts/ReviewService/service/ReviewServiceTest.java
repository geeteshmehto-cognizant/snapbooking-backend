package com.cts.ReviewService.service;

import com.cts.ReviewService.dto.ReviewRequestDTO;
import com.cts.ReviewService.dto.ReviewResponseDTO;
import com.cts.ReviewService.entity.Review;
import com.cts.ReviewService.exception.ReviewNotFoundException;
import com.cts.ReviewService.repository.ReviewRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ReviewServiceTest {

    @Mock
    private ReviewRepository reviewRepository;

    @InjectMocks
    private ReviewService reviewService;

    private Review review;
    private ReviewRequestDTO requestDTO;

    @BeforeEach
    void setUp() {
        review = Review.builder()
                .reviewId(UUID.randomUUID())
                .userId(UUID.randomUUID())
                .packageId(UUID.randomUUID())
                .rating(5)
                .comment("Excellent package!")
                .timestamp(LocalDateTime.now())
                .build();

        requestDTO = ReviewRequestDTO.builder()
                .userId(UUID.randomUUID())
                .packageId(UUID.randomUUID())
                .rating(5)
                .comment("Excellent package!")
                .build();
    }

    @Test
    void createReview_Success() {
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        ReviewResponseDTO result = reviewService.createReview(requestDTO);

        assertNotNull(result);
        assertNotNull(result.getReviewId());
        assertEquals(5, result.getRating());
        assertEquals("Excellent package!", result.getComment());
        verify(reviewRepository, times(1)).save(any(Review.class));
    }

    @Test
    void updateReview_Success() {
        ReviewRequestDTO updateDTO = ReviewRequestDTO.builder()
                .userId(UUID.randomUUID())
                .packageId(UUID.randomUUID())
                .rating(4)
                .comment("Updated comment")
                .build();

        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.findById(reviewId)).thenReturn(Optional.of(review));
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        ReviewResponseDTO result = reviewService.updateReview(reviewId, updateDTO);

        assertNotNull(result);
        verify(reviewRepository, times(1)).findById(reviewId);
        verify(reviewRepository, times(1)).save(any(Review.class));
    }

    @Test
    void updateReview_NotFound() {
        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.findById(reviewId)).thenReturn(Optional.empty());

        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.updateReview(reviewId, requestDTO);
        });

        verify(reviewRepository, times(1)).findById(reviewId);
        verify(reviewRepository, never()).save(any(Review.class));
    }

    @Test
    void deleteReview_Success() {
        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.existsById(reviewId)).thenReturn(true);

        assertDoesNotThrow(() -> reviewService.deleteReview(reviewId));

        verify(reviewRepository, times(1)).existsById(reviewId);
        verify(reviewRepository, times(1)).deleteById(reviewId);
    }

    @Test
    void deleteReview_NotFound() {
        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.existsById(reviewId)).thenReturn(false);

        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.deleteReview(reviewId);
        });

        verify(reviewRepository, times(1)).existsById(reviewId);
        verify(reviewRepository, never()).deleteById(reviewId);
    }

    @Test
    void getReviewById_Success() {
        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.findById(reviewId)).thenReturn(Optional.of(review));

        ReviewResponseDTO result = reviewService.getReviewById(reviewId);

        assertNotNull(result);
        assertNotNull(result.getReviewId());
        verify(reviewRepository, times(1)).findById(reviewId);
    }

    @Test
    void getReviewById_NotFound() {
        UUID reviewId = UUID.randomUUID();
        when(reviewRepository.findById(reviewId)).thenReturn(Optional.empty());

        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.getReviewById(reviewId);
        });

        verify(reviewRepository, times(1)).findById(reviewId);
    }

    @Test
    void getReviewsByPackageId_Success() {
        List<Review> reviews = Arrays.asList(review);
        UUID packageId = UUID.randomUUID();
        when(reviewRepository.findByPackageId(packageId)).thenReturn(reviews);

        List<ReviewResponseDTO> result = reviewService.getReviewsByPackageId(packageId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertNotNull(result.get(0).getReviewId());
        verify(reviewRepository, times(1)).findByPackageId(packageId);
    }

    @Test
    void getReviewsByUserId_Success() {
        List<Review> reviews = Arrays.asList(review);
        UUID userId = UUID.randomUUID();
        when(reviewRepository.findByUserId(userId)).thenReturn(reviews);

        List<ReviewResponseDTO> result = reviewService.getReviewsByUserId(userId);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertNotNull(result.get(0).getReviewId());
        verify(reviewRepository, times(1)).findByUserId(userId);
    }

    @Test
    void getAverageRatingByPackageId_Success() {
        UUID packageId = UUID.randomUUID();
        when(reviewRepository.findAverageRatingByPackageId(packageId)).thenReturn(4.5);

        Double result = reviewService.getAverageRatingByPackageId(packageId);

        assertEquals(4.5, result);
        verify(reviewRepository, times(1)).findAverageRatingByPackageId(packageId);
    }

    @Test
    void getReviewCountByPackageId_Success() {
        UUID packageId = UUID.randomUUID();
        when(reviewRepository.countByPackageId(packageId)).thenReturn(5L);

        Long result = reviewService.getReviewCountByPackageId(packageId);

        assertEquals(5L, result);
        verify(reviewRepository, times(1)).countByPackageId(packageId);
    }
}