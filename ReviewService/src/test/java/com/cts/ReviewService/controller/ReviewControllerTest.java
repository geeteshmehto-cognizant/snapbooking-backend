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

    @BeforeEach
    void setUp() {
        requestDTO = ReviewRequestDTO.builder()
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent package!")
                .build();

        responseDTO = ReviewResponseDTO.builder()
                .reviewId(1L)
                .userId(1L)
                .packageId(1L)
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
                .andExpect(jsonPath("$.reviewId").value(1L))
                .andExpect(jsonPath("$.rating").value(5))
                .andExpect(jsonPath("$.comment").value("Excellent package!"));
    }

    @Test
    void createReview_ValidationError() throws Exception {
        ReviewRequestDTO invalidDTO = ReviewRequestDTO.builder()
                .userId(null)
                .packageId(1L)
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
        when(reviewService.updateReview(eq(1L), any(ReviewRequestDTO.class))).thenReturn(responseDTO);

        mockMvc.perform(put("/api/reviews/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.reviewId").value(1L))
                .andExpect(jsonPath("$.rating").value(5));
    }

    @Test
    void updateReview_NotFound() throws Exception {
        when(reviewService.updateReview(eq(1L), any(ReviewRequestDTO.class)))
                .thenThrow(new ReviewNotFoundException("Review not found"));

        mockMvc.perform(put("/api/reviews/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isNotFound());
    }

    @Test
    void deleteReview_Success() throws Exception {
        mockMvc.perform(delete("/api/reviews/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Review deleted successfully"));
    }

    @Test
    void getReviewById_Success() throws Exception {
        when(reviewService.getReviewById(1L)).thenReturn(responseDTO);

        mockMvc.perform(get("/api/reviews/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.reviewId").value(1L))
                .andExpect(jsonPath("$.rating").value(5));
    }

    @Test
    void getReviewById_NotFound() throws Exception {
        when(reviewService.getReviewById(1L))
                .thenThrow(new ReviewNotFoundException("Review not found"));

        mockMvc.perform(get("/api/reviews/1"))
                .andExpect(status().isNotFound());
    }

    @Test
    void getReviewsByPackageId_Success() throws Exception {
        List<ReviewResponseDTO> reviews = Arrays.asList(responseDTO);
        when(reviewService.getReviewsByPackageId(1L)).thenReturn(reviews);

        mockMvc.perform(get("/api/reviews/package/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].reviewId").value(1L));
    }

    @Test
    void getReviewsByUserId_Success() throws Exception {
        List<ReviewResponseDTO> reviews = Arrays.asList(responseDTO);
        when(reviewService.getReviewsByUserId(1L)).thenReturn(reviews);

        mockMvc.perform(get("/api/reviews/user/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].reviewId").value(1L));
    }

    @Test
    void getAverageRating_Success() throws Exception {
        when(reviewService.getAverageRatingByPackageId(1L)).thenReturn(4.5);
        when(reviewService.getReviewCountByPackageId(1L)).thenReturn(10L);

        mockMvc.perform(get("/api/reviews/package/1/average-rating"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.packageId").value(1L))
                .andExpect(jsonPath("$.averageRating").value(4.5))
                .andExpect(jsonPath("$.totalReviews").value(10L));
    }
}