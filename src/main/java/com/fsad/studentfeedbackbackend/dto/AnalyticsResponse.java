package com.fsad.studentfeedbackbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * DTO for analytics response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AnalyticsResponse {

    private Long questionId;
    private String questionText;
    private String questionType;
    private Long totalResponses;
    private Double averageRating;  // For RATING type questions
    private List<String> textComments;  // For TEXT type questions
}

