package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.FeedbackFormRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackFormResponse;
import com.fsad.studentfeedbackbackend.service.FeedbackFormService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for feedback form management endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/forms")
@CrossOrigin(origins = "*", maxAge = 3600)
public class FeedbackFormController {

    @Autowired
    private FeedbackFormService feedbackFormService;

    /**
     * Create a new feedback form.
     */
    @PostMapping
    public ResponseEntity<FeedbackFormResponse> createFeedbackForm(@Valid @RequestBody FeedbackFormRequest feedbackFormRequest) {
        log.info("Creating feedback form: {}", feedbackFormRequest.getTitle());
        FeedbackFormResponse response = feedbackFormService.createFeedbackForm(feedbackFormRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all feedback forms.
     */
    @GetMapping
    public ResponseEntity<List<FeedbackFormResponse>> getAllFeedbackForms() {
        log.info("Fetching all feedback forms");
        List<FeedbackFormResponse> forms = feedbackFormService.getAllFeedbackForms();
        return ResponseEntity.ok(forms);
    }

    /**
     * Get feedback form by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<FeedbackFormResponse> getFeedbackFormById(@PathVariable Long id) {
        log.info("Fetching feedback form by id: {}", id);
        return feedbackFormService.getFeedbackFormById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Update a feedback form.
     */
    @PutMapping("/{id}")
    public ResponseEntity<FeedbackFormResponse> updateFeedbackForm(@PathVariable Long id, @Valid @RequestBody FeedbackFormRequest feedbackFormRequest) {
        log.info("Updating feedback form: {}", id);
        FeedbackFormResponse response = feedbackFormService.updateFeedbackForm(id, feedbackFormRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a feedback form.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFeedbackForm(@PathVariable Long id) {
        log.info("Deleting feedback form: {}", id);
        feedbackFormService.deleteFeedbackForm(id);
        return ResponseEntity.noContent().build();
    }
}

