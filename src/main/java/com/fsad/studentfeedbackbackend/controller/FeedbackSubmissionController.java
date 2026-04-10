package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.FeedbackSubmissionRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackSubmissionResponse;
import com.fsad.studentfeedbackbackend.service.FeedbackSubmissionService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for feedback submission endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/submissions")
@CrossOrigin(origins = "*", maxAge = 3600)
public class FeedbackSubmissionController {

    @Autowired
    private FeedbackSubmissionService feedbackSubmissionService;

    /**
     * Submit feedback for a feedback form.
     */
    @PostMapping
    public ResponseEntity<FeedbackSubmissionResponse> submitFeedback(@Valid @RequestBody FeedbackSubmissionRequest request) {
        log.info("Submitting feedback for form: {}", request.getFeedbackFormId());
        FeedbackSubmissionResponse response = feedbackSubmissionService.submitFeedback(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all feedback submissions.
     */
    @GetMapping
    public ResponseEntity<List<FeedbackSubmissionResponse>> getAllSubmissions() {
        log.info("Fetching all feedback submissions");
        List<FeedbackSubmissionResponse> submissions = feedbackSubmissionService.getAllSubmissions();
        return ResponseEntity.ok(submissions);
    }

    /**
     * Get submission by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FeedbackSubmissionResponse> getSubmissionById(@PathVariable Long id) {
        log.info("Fetching submission by id: {}", id);
        return feedbackSubmissionService.getSubmissionById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Get submissions by feedback form ID.
     */
    @GetMapping("/form/{formId}")
    public ResponseEntity<List<FeedbackSubmissionResponse>> getSubmissionsByFormId(@PathVariable Long formId) {
        log.info("Fetching submissions for form: {}", formId);
        List<FeedbackSubmissionResponse> submissions = feedbackSubmissionService.getSubmissionsByFeedbackFormId(formId);
        return ResponseEntity.ok(submissions);
    }

    /**
     * Get submissions by student ID.
     */
    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<FeedbackSubmissionResponse>> getSubmissionsByStudentId(@PathVariable Long studentId) {
        log.info("Fetching submissions for student: {}", studentId);
        List<FeedbackSubmissionResponse> submissions = feedbackSubmissionService.getSubmissionsByStudentId(studentId);
        return ResponseEntity.ok(submissions);
    }
}

