package com.fsad.studentfeedbackbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for question response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QuestionResponse {

    private Long id;
    private String questionText;
    private String questionType;
    private Long feedbackFormId;
    private String feedbackFormTitle;
    private Integer questionOrder;
}

