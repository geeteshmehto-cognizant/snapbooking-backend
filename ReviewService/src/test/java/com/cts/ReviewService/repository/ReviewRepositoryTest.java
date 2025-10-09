package com.cts.ReviewService.repository;

import com.cts.ReviewService.entity.Review;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@DataJpaTest
class ReviewRepositoryTest {

    @Autowired
    private TestEntityManager entityManager;

    @Autowired
    private ReviewRepository reviewRepository;

    private Review review1;
    private Review review2;

    @BeforeEach
    void setUp() {
        review1 = Review.builder()
                .userId(UUID.randomUUID())
                .packageId(UUID.randomUUID())
                .rating(5)
                .comment("Excellent package!")
                .timestamp(LocalDateTime.now())
                .build();

        review2 = Review.builder()
                .userId(UUID.randomUUID())
                .packageId(review1.getPackageId())
                .rating(4)
                .comment("Good package!")
                .timestamp(LocalDateTime.now())
                .build();

        entityManager.persistAndFlush(review1);
        entityManager.persistAndFlush(review2);
    }

    @Test
    void findByPackageId_Success() {
        List<Review> reviews = reviewRepository.findByPackageId(review1.getPackageId());

        assertEquals(2, reviews.size());
        assertTrue(reviews.stream().allMatch(r -> r.getPackageId().equals(review1.getPackageId())));
    }

    @Test
    void findByUserId_Success() {
        List<Review> reviews = reviewRepository.findByUserId(review1.getUserId());

        assertEquals(1, reviews.size());
        assertEquals(review1.getUserId(), reviews.get(0).getUserId());
    }

    @Test
    void findAverageRatingByPackageId_Success() {
        Double averageRating = reviewRepository.findAverageRatingByPackageId(review1.getPackageId());

        assertEquals(4.5, averageRating);
    }

    @Test
    void countByPackageId_Success() {
        Long count = reviewRepository.countByPackageId(review1.getPackageId());

        assertEquals(2L, count);
    }

    @Test
    void findByPackageId_EmptyResult() {
        List<Review> reviews = reviewRepository.findByPackageId(UUID.randomUUID());

        assertTrue(reviews.isEmpty());
    }

    @Test
    void findAverageRatingByPackageId_NoReviews() {
        Double averageRating = reviewRepository.findAverageRatingByPackageId(UUID.randomUUID());

        assertNull(averageRating);
    }
}