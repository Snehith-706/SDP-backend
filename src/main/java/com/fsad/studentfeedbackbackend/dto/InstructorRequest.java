package com.fsad.studentfeedbackbackend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for instructor creation request.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstructorRequest {

    @NotBlank(message = "Instructor name is required")
    @Size(min = 3, max = 100, message = "Instructor name must be between 3 and 100 characters")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Department is required")
    @Size(min = 2, max = 100, message = "Department must be between 2 and 100 characters")
    private String department;
}

