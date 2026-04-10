package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.FeedbackFormRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackFormResponse;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for FeedbackForm operations.
 */
public interface FeedbackFormService {
    FeedbackFormResponse createFeedbackForm(FeedbackFormRequest feedbackFormRequest);
    Optional<FeedbackFormResponse> getFeedbackFormById(Long id);
    List<FeedbackFormResponse> getAllFeedbackForms();
    FeedbackFormResponse updateFeedbackForm(Long id, FeedbackFormRequest feedbackFormRequest);
    void deleteFeedbackForm(Long id);
}

