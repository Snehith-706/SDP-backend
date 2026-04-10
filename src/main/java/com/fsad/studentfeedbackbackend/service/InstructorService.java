package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.InstructorRequest;
import com.fsad.studentfeedbackbackend.dto.InstructorResponse;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Instructor operations.
 */
public interface InstructorService {
    InstructorResponse createInstructor(InstructorRequest instructorRequest);
    Optional<InstructorResponse> getInstructorById(Long id);
    List<InstructorResponse> getAllInstructors();
    InstructorResponse updateInstructor(Long id, InstructorRequest instructorRequest);
    void deleteInstructor(Long id);
}

