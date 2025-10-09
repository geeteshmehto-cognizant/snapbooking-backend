package com.cts.reviewService.dto;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for receiving an agent's response to a review.
 */
@Data
@NoArgsConstructor
public class AgentResponseDto {
    private String agentResponse;
}
