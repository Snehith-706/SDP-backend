package com.fsad.studentfeedbackbackend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * DTO for instructor response.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstructorResponse {

    private Long id;
    private String name;
    private String email;
    private String department;
}

