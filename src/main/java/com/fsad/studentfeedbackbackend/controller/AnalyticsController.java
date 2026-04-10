package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.AnalyticsResponse;
import com.fsad.studentfeedbackbackend.service.AnalyticsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for analytics endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/analytics")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AnalyticsController {

    @Autowired
    private AnalyticsService analyticsService;

    /**
     * Get analytics for a specific question.
     * Returns total responses, average rating (for RATING type), and text comments (for TEXT type).
     */
    @GetMapping("/question/{questionId}")
    public ResponseEntity<AnalyticsResponse> getQuestionAnalytics(@PathVariable Long questionId) {
        log.info("Fetching analytics for question: {}", questionId);
        AnalyticsResponse response = analyticsService.getQuestionAnalytics(questionId);
        return ResponseEntity.ok(response);
    }
}

