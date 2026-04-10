package com.fsad.studentfeedbackbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for individual feedback answer response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackAnswerResponse {

    private Long id;
    private Long questionId;
    private String questionText;
    private String questionType;
    private Integer ratingAnswer;
    private String textAnswer;
}

