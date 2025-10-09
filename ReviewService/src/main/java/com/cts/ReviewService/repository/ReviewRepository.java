package com.cts.ReviewService.repository;

import com.cts.ReviewService.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface ReviewRepository extends JpaRepository<Review, UUID> {
    
    List<Review> findByPackageId(UUID packageId);
    
    List<Review> findByUserId(UUID userId);
    
    @Query("SELECT AVG(r.rating) FROM Review r WHERE r.packageId = :packageId")
    Double findAverageRatingByPackageId(@Param("packageId") UUID packageId);
    
    @Query("SELECT COUNT(r) FROM Review r WHERE r.packageId = :packageId")
    Long countByPackageId(@Param("packageId") UUID packageId);
}