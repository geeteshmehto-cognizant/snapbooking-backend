package com.cts.ReviewService.dto;

import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReviewDTOTest {

    @Test
    void reviewRequestDTO_Builder() {
        ReviewRequestDTO dto = ReviewRequestDTO.builder()
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent!")
                .build();

        assertEquals(1L, dto.getUserId());
        assertEquals(1L, dto.getPackageId());
        assertEquals(5, dto.getRating());
        assertEquals("Excellent!", dto.getComment());
    }

    @Test
    void reviewRequestDTO_AllArgsConstructor() {
        ReviewRequestDTO dto = new ReviewRequestDTO(1L, 1L, 5, "Great!");

        assertEquals(1L, dto.getUserId());
        assertEquals(1L, dto.getPackageId());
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
        LocalDateTime now = LocalDateTime.now();
        
        ReviewResponseDTO dto = ReviewResponseDTO.builder()
                .reviewId(1L)
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent!")
                .timestamp(now)
                .build();

        assertEquals(1L, dto.getReviewId());
        assertEquals(1L, dto.getUserId());
        assertEquals(1L, dto.getPackageId());
        assertEquals(5, dto.getRating());
        assertEquals("Excellent!", dto.getComment());
        assertEquals(now, dto.getTimestamp());
    }

    @Test
    void reviewResponseDTO_AllArgsConstructor() {
        LocalDateTime now = LocalDateTime.now();
        
        ReviewResponseDTO dto = new ReviewResponseDTO(1L, 1L, 1L, 5, "Great!", now);

        assertEquals(1L, dto.getReviewId());
        assertEquals(1L, dto.getUserId());
        assertEquals(1L, dto.getPackageId());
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
        
        dto.setUserId(1L);
        dto.setPackageId(1L);
        dto.setRating(4);
        dto.setComment("Good");

        assertEquals(1L, dto.getUserId());
        assertEquals(1L, dto.getPackageId());
        assertEquals(4, dto.getRating());
        assertEquals("Good", dto.getComment());
    }

    @Test
    void reviewResponseDTO_SettersAndGetters() {
        ReviewResponseDTO dto = new ReviewResponseDTO();
        LocalDateTime now = LocalDateTime.now();
        
        dto.setReviewId(1L);
        dto.setUserId(1L);
        dto.setPackageId(1L);
        dto.setRating(4);
        dto.setComment("Good");
        dto.setTimestamp(now);

        assertEquals(1L, dto.getReviewId());
        assertEquals(1L, dto.getUserId());
        assertEquals(1L, dto.getPackageId());
        assertEquals(4, dto.getRating());
        assertEquals("Good", dto.getComment());
        assertEquals(now, dto.getTimestamp());
    }
}