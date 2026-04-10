package com.fsad.studentfeedbackbackend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for feedback form creation request.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackFormRequest {

    @NotBlank(message = "Form title is required")
    @Size(min = 3, max = 100, message = "Title must be between 3 and 100 characters")
    private String title;

    @Size(max = 500, message = "Description must not exceed 500 characters")
    private String description;

    @NotNull(message = "Course ID is required")
    private Long courseId;

    @NotNull(message = "Instructor ID is required")
    private Long instructorId;
}

