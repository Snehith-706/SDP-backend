package com.fsad.studentfeedbackbackend.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for individual answer in feedback submission.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnswerRequest {

    @NotNull(message = "Question ID is required")
    private Long questionId;

    private Integer ratingAnswer;      // For RATING type questions
    private String textAnswer;         // For TEXT type questions
}

