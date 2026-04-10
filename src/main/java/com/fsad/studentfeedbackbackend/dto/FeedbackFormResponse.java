package com.fsad.studentfeedbackbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO for feedback form response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackFormResponse {

    private Long id;
    private String title;
    private String description;
    private Boolean active;
    private Long courseId;
    private String courseName;
    private Long instructorId;
    private String instructorName;
    private Long createdById;
    private String createdByName;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}

