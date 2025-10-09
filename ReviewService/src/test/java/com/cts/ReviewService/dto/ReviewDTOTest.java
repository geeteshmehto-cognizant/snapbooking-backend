package com.cts.ReviewService.dto;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

class ReviewDTOTest {

    @Test
    void reviewRequestDTO_Builder() {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        ReviewRequestDTO dto = ReviewRequestDTO.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Excellent!")
                .build();

        assertEquals(userId, dto.getUserId());
        assertEquals(packageId, dto.getPackageId());
        assertEquals(5, dto.getRating());
        assertEquals("Excellent!", dto.getComment());
    }

    @Test
    void reviewRequestDTO_AllArgsConstructor() {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        ReviewRequestDTO dto = new ReviewRequestDTO(userId, packageId, 5, "Great!");

        assertEquals(userId, dto.getUserId());
        assertEquals(packageId, dto.getPackageId());
        assertEquals(5, dto.getRating());
        assertEquals("Great!", dto.getComment());
    }

    @Test
    void reviewRequestDTO_NoArgsConstructor() {
        ReviewRequestDTO dto = new ReviewRequestDTO();

        assertNull(dto.getUserId());
        assertNull(dto.getPackageId());
        assertNull(dto.getRating());
        assertNull(dto.getComment());
    }

    @Test
    void reviewResponseDTO_Builder() {
        UUID reviewId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        
        ReviewResponseDTO dto = ReviewResponseDTO.builder()
                .reviewId(reviewId)
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Excellent!")
                .timestamp(now)
                .build();

        assertEquals(reviewId, dto.getReviewId());
        assertEquals(userId, dto.getUserId());
        assertEquals(packageId, dto.getPackageId());
        assertEquals(5, dto.getRating());
        assertEquals("Excellent!", dto.getComment());
        assertEquals(now, dto.getTimestamp());
    }

    @Test
    void reviewResponseDTO_AllArgsConstructor() {
        UUID reviewId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        
        ReviewResponseDTO dto = new ReviewResponseDTO(reviewId, userId, packageId, 5, "Great!", now);

        assertEquals(reviewId, dto.getReviewId());
        assertEquals(userId, dto.getUserId());
        assertEquals(packageId, dto.getPackageId());
        assertEquals(5, dto.getRating());
        assertEquals("Great!", dto.getComment());
        assertEquals(now, dto.getTimestamp());
    }

    @Test
    void reviewResponseDTO_NoArgsConstructor() {
        ReviewResponseDTO dto = new ReviewResponseDTO();

        assertNull(dto.getReviewId());
        assertNull(dto.getUserId());
        assertNull(dto.getPackageId());
        assertNull(dto.getRating());
        assertNull(dto.getComment());
        assertNull(dto.getTimestamp());
    }

    @Test
    void reviewRequestDTO_SettersAndGetters() {
        ReviewRequestDTO dto = new ReviewRequestDTO();
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        dto.setUserId(userId);
        dto.setPackageId(packageId);
        dto.setRating(4);
        dto.setComment("Good");

        assertEquals(userId, dto.getUserId());
        assertEquals(packageId, dto.getPackageId());
        assertEquals(4, dto.getRating());
        assertEquals("Good", dto.getComment());
    }

    @Test
    void reviewResponseDTO_SettersAndGetters() {
        ReviewResponseDTO dto = new ReviewResponseDTO();
        UUID reviewId = UUID.randomUUID();
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        LocalDateTime now = LocalDateTime.now();
        
        dto.setReviewId(reviewId);
        dto.setUserId(userId);
        dto.setPackageId(packageId);
        dto.setRating(4);
        dto.setComment("Good");
        dto.setTimestamp(now);

        assertEquals(reviewId, dto.getReviewId());
        assertEquals(userId, dto.getUserId());
        assertEquals(packageId, dto.getPackageId());
        assertEquals(4, dto.getRating());
        assertEquals("Good", dto.getComment());
        assertEquals(now, dto.getTimestamp());
    }
}