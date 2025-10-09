package com.cts.ReviewService.dto;

import lombok.*;
import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReviewResponseDTO {
    
    private UUID reviewId;
    private UUID userId;
    private UUID packageId;
    private Integer rating;
    private String comment;
    private LocalDateTime timestamp;
}