package com.fsad.studentfeedbackbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for question creation request.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionRequest {

    @NotBlank(message = "Question text is required")
    @Size(min = 5, max = 500, message = "Question text must be between 5 and 500 characters")
    private String questionText;

    @NotBlank(message = "Question type is required")
    private String questionType; // RATING or TEXT

    @NotNull(message = "Feedback form ID is required")
    private Long feedbackFormId;

    private Integer questionOrder = 0;
}

