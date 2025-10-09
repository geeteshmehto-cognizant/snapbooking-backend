package com.cts.reviewService.repository;


import com.cts.reviewService.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

/**
 * Spring Data JPA repository for the Review entity.
 * The primary key type is updated to UUID.
 */
@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {

    /**
     * Finds all reviews associated with a specific packageId.
     * @param packageId The UUID of the package to find reviews for.
     * @return A list of reviews for the given packageId.
     */
    List<Review> findByPackageId(UUID packageId);
}

