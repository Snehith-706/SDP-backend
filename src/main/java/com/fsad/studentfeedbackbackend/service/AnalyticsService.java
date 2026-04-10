package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.AnalyticsResponse;

/**
 * Service interface for Analytics operations.
 */
public interface AnalyticsService {
    AnalyticsResponse getQuestionAnalytics(Long questionId);
}

