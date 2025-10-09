package com.cts.ReviewService.integration;

import com.cts.ReviewService.dto.ReviewRequestDTO;
import com.cts.ReviewService.entity.Review;
import com.cts.ReviewService.repository.ReviewRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureWebMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@AutoConfigureWebMvc
@TestPropertySource(properties = {
    "spring.datasource.url=jdbc:h2:mem:testdb",
    "spring.jpa.hibernate.ddl-auto=create-drop"
})
@Transactional
class ReviewServiceIntegrationTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private ReviewRepository reviewRepository;

    @Autowired
    private ObjectMapper objectMapper;

    private MockMvc mockMvc;

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        reviewRepository.deleteAll();
    }

    @Test
    void createReview_IntegrationTest() throws Exception {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        ReviewRequestDTO requestDTO = ReviewRequestDTO.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Excellent package!")
                .build();

        mockMvc.perform(post("/api/reviews/create")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.userId").value(userId.toString()))
                .andExpect(jsonPath("$.packageId").value(packageId.toString()))
                .andExpect(jsonPath("$.rating").value(5))
                .andExpect(jsonPath("$.comment").value("Excellent package!"));
    }

    @Test
    void getReviewsByPackageId_IntegrationTest() throws Exception {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        Review review = Review.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Great package!")
                .build();
        reviewRepository.save(review);

        mockMvc.perform(get("/api/reviews/package/" + packageId))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isArray())
                .andExpect(jsonPath("$[0].userId").value(userId.toString()))
                .andExpect(jsonPath("$[0].packageId").value(packageId.toString()));
    }

    @Test
    void updateReview_IntegrationTest() throws Exception {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        Review review = Review.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(4)
                .comment("Good package!")
                .build();
        Review savedReview = reviewRepository.save(review);

        ReviewRequestDTO updateDTO = ReviewRequestDTO.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(5)
                .comment("Updated: Excellent package!")
                .build();

        mockMvc.perform(put("/api/reviews/" + savedReview.getReviewId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updateDTO)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.rating").value(5))
                .andExpect(jsonPath("$.comment").value("Updated: Excellent package!"));
    }

    @Test
    void deleteReview_IntegrationTest() throws Exception {
        UUID userId = UUID.randomUUID();
        UUID packageId = UUID.randomUUID();
        
        Review review = Review.builder()
                .userId(userId)
                .packageId(packageId)
                .rating(4)
                .comment("Good package!")
                .build();
        Review savedReview = reviewRepository.save(review);

        mockMvc.perform(delete("/api/reviews/" + savedReview.getReviewId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.message").value("Review deleted successfully"));
    }
}