package com.cts.reviewService.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Data Transfer Object for Review.
 * ID fields are now of type UUID to match the entity.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ReviewDto {

    private UUID id;
    private UUID packageId;
    private UUID userId;
    private String userName;
    private int rating;
    private String comment;
    private LocalDate reviewDate;
    private String agentResponse;
    private LocalDate responseDate;
}