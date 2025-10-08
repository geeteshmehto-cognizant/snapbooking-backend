package com.cts.ReviewService.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReviewTest {

    @Test
    void createReview_WithBuilder() {
        LocalDateTime now = LocalDateTime.now();
        
        Review review = Review.builder()
                .reviewId(1L)
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent package!")
                .timestamp(now)
                .build();

        assertEquals(1L, review.getReviewId());
        assertEquals(1L, review.getUserId());
        assertEquals(1L, review.getPackageId());
        assertEquals(5, review.getRating());
        assertEquals("Excellent package!", review.getComment());
        assertEquals(now, review.getTimestamp());
    }

    @Test
    void createReview_WithConstructor() {
        Review review = new Review(1L, 1L, 5, "Great package!");

        assertEquals(1L, review.getUserId());
        assertEquals(1L, review.getPackageId());
        assertEquals(5, review.getRating());
        assertEquals("Great package!", review.getComment());
        assertNotNull(review.getTimestamp());
    }

    @Test
    void createReview_NoArgsConstructor() {
        Review review = new Review();

        assertNull(review.getReviewId());
        assertNull(review.getUserId());
        assertNull(review.getPackageId());
        assertNull(review.getRating());
        assertNull(review.getComment());
        assertNull(review.getTimestamp());
    }

    @Test
    void settersAndGetters() {
        Review review = new Review();
        LocalDateTime now = LocalDateTime.now();

        review.setReviewId(1L);
        review.setUserId(1L);
        review.setPackageId(1L);
        review.setRating(4);
        review.setComment("Good package");
        review.setTimestamp(now);

        assertEquals(1L, review.getReviewId());
        assertEquals(1L, review.getUserId());
        assertEquals(1L, review.getPackageId());
        assertEquals(4, review.getRating());
        assertEquals("Good package", review.getComment());
        assertEquals(now, review.getTimestamp());
    }

    @Test
    void onCreate_SetsTimestamp() {
        Review review = new Review();
        
        review.onCreate();
        
        assertNotNull(review.getTimestamp());
        assertTrue(review.getTimestamp().isBefore(LocalDateTime.now().plusSeconds(1)));
    }
}