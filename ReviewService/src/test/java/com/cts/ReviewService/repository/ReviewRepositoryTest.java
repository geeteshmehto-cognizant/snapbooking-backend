package com.cts.ReviewService.repository;

import com.cts.ReviewService.entity.Review;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.orm.jpa.TestEntityManager;

import java.time.LocalDateTime;
import java.util.List;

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
                .userId(1L)
                .packageId(1L)
                .rating(5)
                .comment("Excellent package!")
                .timestamp(LocalDateTime.now())
                .build();

        review2 = Review.builder()
                .userId(2L)
                .packageId(1L)
                .rating(4)
                .comment("Good package!")
                .timestamp(LocalDateTime.now())
                .build();

        entityManager.persistAndFlush(review1);
        entityManager.persistAndFlush(review2);
    }

    @Test
    void findByPackageId_Success() {
        List<Review> reviews = reviewRepository.findByPackageId(1L);

        assertEquals(2, reviews.size());
        assertTrue(reviews.stream().allMatch(r -> r.getPackageId().equals(1L)));
    }

    @Test
    void findByUserId_Success() {
        List<Review> reviews = reviewRepository.findByUserId(1L);

        assertEquals(1, reviews.size());
        assertEquals(1L, reviews.get(0).getUserId());
    }

    @Test
    void findAverageRatingByPackageId_Success() {
        Double averageRating = reviewRepository.findAverageRatingByPackageId(1L);

        assertEquals(4.5, averageRating);
    }

    @Test
    void countByPackageId_Success() {
        Long count = reviewRepository.countByPackageId(1L);

        assertEquals(2L, count);
    }

    @Test
    void findByPackageId_EmptyResult() {
        List<Review> reviews = reviewRepository.findByPackageId(999L);

        assertTrue(reviews.isEmpty());
    }

    @Test
    void findAverageRatingByPackageId_NoReviews() {
        Double averageRating = reviewRepository.findAverageRatingByPackageId(999L);

        assertNull(averageRating);
    }
}