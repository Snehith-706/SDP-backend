package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.InstructorRequest;
import com.fsad.studentfeedbackbackend.dto.InstructorResponse;
import com.fsad.studentfeedbackbackend.service.InstructorService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for instructor management endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/instructors")
@CrossOrigin(origins = "*", maxAge = 3600)
public class InstructorController {

    @Autowired
    private InstructorService instructorService;

    /**
     * Create a new instructor.
     */
    @PostMapping
    public ResponseEntity<InstructorResponse> createInstructor(@Valid @RequestBody InstructorRequest instructorRequest) {
        log.info("Creating instructor: {}", instructorRequest.getEmail());
        InstructorResponse response = instructorService.createInstructor(instructorRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all instructors.
     */
    @GetMapping
    public ResponseEntity<List<InstructorResponse>> getAllInstructors() {
        log.info("Fetching all instructors");
        List<InstructorResponse> instructors = instructorService.getAllInstructors();
        return ResponseEntity.ok(instructors);
    }

    /**
     * Get instructor by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<InstructorResponse> getInstructorById(@PathVariable Long id) {
        log.info("Fetching instructor by id: {}", id);
        return instructorService.getInstructorById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Update an instructor.
     */
    @PutMapping("/{id}")
    public ResponseEntity<InstructorResponse> updateInstructor(@PathVariable Long id, @Valid @RequestBody InstructorRequest instructorRequest) {
        log.info("Updating instructor: {}", id);
        InstructorResponse response = instructorService.updateInstructor(id, instructorRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete an instructor.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInstructor(@PathVariable Long id) {
        log.info("Deleting instructor: {}", id);
        instructorService.deleteInstructor(id);
        return ResponseEntity.noContent().build();
    }
}

