package com.cts.ReviewService.controller;

import com.cts.ReviewService.dto.ReviewRequestDTO;
import com.cts.ReviewService.dto.ReviewResponseDTO;
import com.cts.ReviewService.exception.ReviewNotFoundException;
import com.cts.ReviewService.service.ReviewService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ReviewController.class)
class ReviewControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ReviewService reviewService;

    @Autowired
    private ObjectMapper objectMapper;

    private ReviewRequestDTO requestDTO;
    private ReviewResponseDTO responseDTO;
    private UUID reviewId;
    private UUID userId;
    private UUID packageId;

    @BeforeEach
    void setUp() {
        reviewId = UUID.randomUUID();
        userId = UUID.randomUUID();
        packageId = UUID.randomUUID();
        
        requestDTO = ReviewRequestDTO.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Excellent package!")
                .build();

        responseDTO = ReviewResponseDTO.builder()
                .reviewId(reviewId)
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Excellent package!")
                .timestamp(LocalDateTime.now())
                .build();
    }

    @Test
    void createReview_Success() throws Exception {
        when(reviewService.createReview(any(ReviewRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(post("/api/reviews/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.reviewId").exists())
                .andExpect(jsonPath("$.rating").value(5))
                .andExpect(jsonPath("$.comment").value("Excellent package!"));
    }

    @Test
    void createReview_ValidationError() throws Exception {
        ReviewRequestDTO invalidDTO = ReviewRequestDTO.builder()
                .userId(null)
                .packageId(packageId)
                .rating(6)
                .comment("")
                .build();

        mockMvc.perform(post("/api/reviews/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalidDTO)))
                .andExpect(status().isBadRequest());
    }

    @Test
    void updateReview_Success() throws Exception {
        when(reviewService.updateReview(eq(reviewId), any(ReviewRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(put("/api/reviews/" + reviewId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.reviewId").exists())
                .andExpect(jsonPath("$.rating").value(5));
    }

    @Test
    void updateReview_NotFound() throws Exception {
        when(reviewService.updateReview(eq(reviewId), any(ReviewRequestDTO.class)))
                .thenThrow(new ReviewNotFoundException("Review not found"));

        mockMvc.perform(put("/api/reviews/" + reviewId)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteReview_Success() throws Exception {
        mockMvc.perform(delete("/api/reviews/" + reviewId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Review deleted successfully"));
    }

    @Test
    void getReviewById_Success() throws Exception {
        when(reviewService.getReviewById(reviewId)).thenReturn(responseDTO);

        mockMvc.perform(get("/api/reviews/" + reviewId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.reviewId").exists())
                .andExpect(jsonPath("$.rating").value(5));
    }

    @Test
    void getReviewById_NotFound() throws Exception {
        when(reviewService.getReviewById(reviewId))
                .thenThrow(new ReviewNotFoundException("Review not found"));

        mockMvc.perform(get("/api/reviews/" + reviewId))
                .andExpect(status().isNotFound());
    }

    @Test
    void getReviewsByPackageId_Success() throws Exception {
        List<ReviewResponseDTO> reviews = Arrays.asList(responseDTO);
        when(reviewService.getReviewsByPackageId(packageId)).thenReturn(reviews);

        mockMvc.perform(get("/api/reviews/package/" + packageId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].reviewId").exists());
    }

    @Test
    void getReviewsByUserId_Success() throws Exception {
        List<ReviewResponseDTO> reviews = Arrays.asList(responseDTO);
        when(reviewService.getReviewsByUserId(userId)).thenReturn(reviews);

        mockMvc.perform(get("/api/reviews/user/" + userId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].reviewId").exists());
    }

    @Test
    void getAverageRating_Success() throws Exception {
        when(reviewService.getAverageRatingByPackageId(packageId)).thenReturn(4.5);
        when(reviewService.getReviewCountByPackageId(packageId)).thenReturn(10L);

        mockMvc.perform(get("/api/reviews/package/" + packageId + "/average-rating"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.packageId").exists())
                .andExpect(jsonPath("$.averageRating").value(4.5))
                .andExpect(jsonPath("$.totalReviews").value(10L));
    }
}