package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.QuestionRequest;
import com.fsad.studentfeedbackbackend.dto.QuestionResponse;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Question operations.
 */
public interface QuestionService {
    QuestionResponse createQuestion(QuestionRequest questionRequest);
    Optional<QuestionResponse> getQuestionById(Long id);
    List<QuestionResponse> getAllQuestions();
    List<QuestionResponse> getQuestionsByFeedbackFormId(Long feedbackFormId);
    QuestionResponse updateQuestion(Long id, QuestionRequest questionRequest);
    void deleteQuestion(Long id);
}

