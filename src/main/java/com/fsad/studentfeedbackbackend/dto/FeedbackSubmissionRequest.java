package com.fsad.studentfeedbackbackend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

/**
 * DTO for feedback submission request.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackSubmissionRequest {

    @NotNull(message = "Student ID is required")
    private Long studentId;

    @NotNull(message = "Feedback Form ID is required")
    private Long feedbackFormId;

    @NotEmpty(message = "At least one answer is required")
    @Valid
    private List<AnswerRequest> answers;
}

