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
                .reviewId(1L)
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent package!")
                .timestamp(LocalDateTime.now())
                .build();

        requestDTO = ReviewRequestDTO.builder()
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent package!")
                .build();
    }

    @Test
    void createReview_Success() {
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        ReviewResponseDTO result = reviewService.createReview(requestDTO);

        assertNotNull(result);
        assertEquals(1L, result.getReviewId());
        assertEquals(5, result.getRating());
        assertEquals("Excellent package!", result.getComment());
        verify(reviewRepository, times(1)).save(any(Review.class));
    }

    @Test
    void updateReview_Success() {
        ReviewRequestDTO updateDTO = ReviewRequestDTO.builder()
                .userId(1L)
                .packageId(1L)
                .rating(4)
                .comment("Updated comment")
                .build();

        when(reviewRepository.findById(1L)).thenReturn(Optional.of(review));
        when(reviewRepository.save(any(Review.class))).thenReturn(review);

        ReviewResponseDTO result = reviewService.updateReview(1L, updateDTO);

        assertNotNull(result);
        verify(reviewRepository, times(1)).findById(1L);
        verify(reviewRepository, times(1)).save(any(Review.class));
    }

    @Test
    void updateReview_NotFound() {
        when(reviewRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.updateReview(1L, requestDTO);
        });

        verify(reviewRepository, times(1)).findById(1L);
        verify(reviewRepository, never()).save(any(Review.class));
    }

    @Test
    void deleteReview_Success() {
        when(reviewRepository.existsById(1L)).thenReturn(true);

        assertDoesNotThrow(() -> reviewService.deleteReview(1L));

        verify(reviewRepository, times(1)).existsById(1L);
        verify(reviewRepository, times(1)).deleteById(1L);
    }

    @Test
    void deleteReview_NotFound() {
        when(reviewRepository.existsById(1L)).thenReturn(false);

        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.deleteReview(1L);
        });

        verify(reviewRepository, times(1)).existsById(1L);
        verify(reviewRepository, never()).deleteById(1L);
    }

    @Test
    void getReviewById_Success() {
        when(reviewRepository.findById(1L)).thenReturn(Optional.of(review));

        ReviewResponseDTO result = reviewService.getReviewById(1L);

        assertNotNull(result);
        assertEquals(1L, result.getReviewId());
        verify(reviewRepository, times(1)).findById(1L);
    }

    @Test
    void getReviewById_NotFound() {
        when(reviewRepository.findById(1L)).thenReturn(Optional.empty());

        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.getReviewById(1L);
        });

        verify(reviewRepository, times(1)).findById(1L);
    }

    @Test
    void getReviewsByPackageId_Success() {
        List<Review> reviews = Arrays.asList(review);
        when(reviewRepository.findByPackageId(1L)).thenReturn(reviews);

        List<ReviewResponseDTO> result = reviewService.getReviewsByPackageId(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getReviewId());
        verify(reviewRepository, times(1)).findByPackageId(1L);
    }

    @Test
    void getReviewsByUserId_Success() {
        List<Review> reviews = Arrays.asList(review);
        when(reviewRepository.findByUserId(1L)).thenReturn(reviews);

        List<ReviewResponseDTO> result = reviewService.getReviewsByUserId(1L);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getReviewId());
        verify(reviewRepository, times(1)).findByUserId(1L);
    }

    @Test
    void getAverageRatingByPackageId_Success() {
        when(reviewRepository.findAverageRatingByPackageId(1L)).thenReturn(4.5);

        Double result = reviewService.getAverageRatingByPackageId(1L);

        assertEquals(4.5, result);
        verify(reviewRepository, times(1)).findAverageRatingByPackageId(1L);
    }

    @Test
    void getReviewCountByPackageId_Success() {
        when(reviewRepository.countByPackageId(1L)).thenReturn(5L);

        Long result = reviewService.getReviewCountByPackageId(1L);

        assertEquals(5L, result);
        verify(reviewRepository, times(1)).countByPackageId(1L);
    }
}