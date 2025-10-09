package com.cts.ReviewService.entity;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ReviewTest {

    @Test
    void createReview_WithBuilder() {
        UUID reviewId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        
        Review review = Review.builder()
                .reviewId(reviewId)
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Excellent package!")
                .timestamp(now)
                .build();

        assertEquals(reviewId, review.getReviewId());
        assertEquals(userId, review.getUserId());
        assertEquals(packageId, review.getPackageId());
        assertEquals(5, review.getRating());
        assertEquals("Excellent package!", review.getComment());
        assertEquals(now, review.getTimestamp());
    }

    @Test
    void createReview_WithConstructor() {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        Review review = new Review(userId, packageId, 5, "Great package!");

        assertEquals(userId, review.getUserId());
        assertEquals(packageId, review.getPackageId());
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
        UUID reviewId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();

        review.setReviewId(reviewId);
        review.setUserId(userId);
        review.setPackageId(packageId);
        review.setRating(4);
        review.setComment("Good package");
        review.setTimestamp(now);

        assertEquals(reviewId, review.getReviewId());
        assertEquals(userId, review.getUserId());
        assertEquals(packageId, review.getPackageId());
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