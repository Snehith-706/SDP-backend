package com.fsad.studentfeedbackbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;
import java.util.List;

/**
 * DTO for feedback submission response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackSubmissionResponse {

    private Long id;
    private Long studentId;
    private String studentName;
    private Long feedbackFormId;
    private String feedbackFormTitle;
    private List<FeedbackAnswerResponse> answers;
    private LocalDateTime submittedAt;
}

