package com.cts.ReviewService.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reviews")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Review {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID reviewId;
    
    @NotNull
    @Column(nullable = false)
    private UUID userId;
    
    @NotNull
    @Column(nullable = false)
    private UUID packageId;
    
    @NotNull
    @Min(1)
    @Max(5)
    @Column(nullable = false)
    private Integer rating;
    
    @NotBlank
    @Size(max = 1000)
    @Column(length = 1000)
    private String comment;
    
    @Column(nullable = false)
    private LocalDateTime timestamp;
    
    @PrePersist
    protected void onCreate() {
        timestamp = LocalDateTime.now();
    }
    
    public Review(UUID userId, UUID packageId, Integer rating, String comment) {
        this.userId = userId;
        this.packageId = packageId;
        this.rating = rating;
        this.comment = comment;
        this.timestamp = LocalDateTime.now();
    }
}