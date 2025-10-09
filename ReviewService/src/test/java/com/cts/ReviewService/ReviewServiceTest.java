package com.cts.ReviewService;

import com.cts.ReviewService.dto.ReviewRequestDTO;
import com.cts.ReviewService.dto.ReviewResponseDTO;
import com.cts.ReviewService.entity.Review;
import com.cts.ReviewService.exception.ReviewNotFoundException;
import com.cts.ReviewService.repository.ReviewRepository;
import com.cts.ReviewService.service.ReviewService;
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
        review = new Review(1L, 1L, 5, "Excellent package!");
        review.setReviewId(1L);
        review.setTimestamp(LocalDateTime.now());
        
        requestDTO = new ReviewRequestDTO(1L, 1L, 5, "Excellent package!");
    }
    
    @Test
    void testCreateReview() {
        when(reviewRepository.save(any(Review.class))).thenReturn(review);
        
        ReviewResponseDTO result = reviewService.createReview(requestDTO);
        
        assertNotNull(result);
        assertEquals(1L, result.getReviewId());
        assertEquals(5, result.getRating());
        assertEquals("Excellent package!", result.getComment());
        verify(reviewRepository, times(1)).save(any(Review.class));
    }
    
    @Test
    void testGetReviewById() {
        when(reviewRepository.findById(1L)).thenReturn(Optional.of(review));
        
        ReviewResponseDTO result = reviewService.getReviewById(1L);
        
        assertNotNull(result);
        assertEquals(1L, result.getReviewId());
        verify(reviewRepository, times(1)).findById(1L);
    }
    
    @Test
    void testGetReviewById_NotFound() {
        when(reviewRepository.findById(1L)).thenReturn(Optional.empty());
        
        assertThrows(ReviewNotFoundException.class, () -> {
            reviewService.getReviewById(1L);
        });
    }
    
    @Test
    void testGetReviewsByPackageId() {
        List<Review> reviews = Arrays.asList(review);
        when(reviewRepository.findByPackageId(1L)).thenReturn(reviews);
        
        List<ReviewResponseDTO> result = reviewService.getReviewsByPackageId(1L);
        
        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals(1L, result.get(0).getReviewId());
        verify(reviewRepository, times(1)).findByPackageId(1L);
    }
    
    @Test
    void testDeleteReview() {
        when(reviewRepository.existsById(1L)).thenReturn(true);
        
        assertDoesNotThrow(() -> reviewService.deleteReview(1L));
        
        verify(reviewRepository, times(1)).existsById(1L);
        verify(reviewRepository, times(1)).deleteById(1L);
    }
}