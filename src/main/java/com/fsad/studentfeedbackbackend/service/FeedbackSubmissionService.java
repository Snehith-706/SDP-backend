package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.FeedbackSubmissionRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackSubmissionResponse;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for FeedbackSubmission operations.
 */
public interface FeedbackSubmissionService {
    FeedbackSubmissionResponse submitFeedback(FeedbackSubmissionRequest request);
    Optional<FeedbackSubmissionResponse> getSubmissionById(Long id);
    List<FeedbackSubmissionResponse> getAllSubmissions();
    List<FeedbackSubmissionResponse> getSubmissionsByFeedbackFormId(Long formId);
    List<FeedbackSubmissionResponse> getSubmissionsByStudentId(Long studentId);
}

