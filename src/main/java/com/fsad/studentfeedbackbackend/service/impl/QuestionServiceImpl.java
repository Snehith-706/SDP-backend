package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.QuestionRequest;
import com.fsad.studentfeedbackbackend.dto.QuestionResponse;
import com.fsad.studentfeedbackbackend.entity.FeedbackForm;
import com.fsad.studentfeedbackbackend.entity.Question;
import com.fsad.studentfeedbackbackend.entity.QuestionType;
import com.fsad.studentfeedbackbackend.repository.FeedbackFormRepository;
import com.fsad.studentfeedbackbackend.repository.QuestionRepository;
import com.fsad.studentfeedbackbackend.service.QuestionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for Question operations.
 */
@Slf4j
@Service
public class QuestionServiceImpl implements QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private FeedbackFormRepository feedbackFormRepository;

    @Override
    public QuestionResponse createQuestion(QuestionRequest questionRequest) {
        log.info("Creating question for feedback form: {}", questionRequest.getFeedbackFormId());

        // Validate feedback form exists
        FeedbackForm feedbackForm = feedbackFormRepository.findById(questionRequest.getFeedbackFormId())
                .orElseThrow(() -> new RuntimeException("Feedback form not found with id: " + questionRequest.getFeedbackFormId()));

        // Validate question type
        try {
            QuestionType.valueOf(questionRequest.getQuestionType().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid question type. Allowed types: RATING, TEXT");
        }

        Question question = new Question();
        question.setQuestionText(questionRequest.getQuestionText());
        question.setQuestionType(QuestionType.valueOf(questionRequest.getQuestionType().toUpperCase()));
        question.setFeedbackForm(feedbackForm);
        question.setQuestionOrder(questionRequest.getQuestionOrder() != null ? questionRequest.getQuestionOrder() : 0);

        question = questionRepository.save(question);
        return convertToResponse(question);
    }

    @Override
    public Optional<QuestionResponse> getQuestionById(Long id) {
        log.info("Fetching question by id: {}", id);
        return questionRepository.findById(id).map(this::convertToResponse);
    }

    @Override
    public List<QuestionResponse> getAllQuestions() {
        log.info("Fetching all questions");
        return questionRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public List<QuestionResponse> getQuestionsByFeedbackFormId(Long feedbackFormId) {
        log.info("Fetching questions for feedback form: {}", feedbackFormId);
        return questionRepository.findAll().stream()
                .filter(q -> q.getFeedbackForm().getId().equals(feedbackFormId))
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public QuestionResponse updateQuestion(Long id, QuestionRequest questionRequest) {
        log.info("Updating question: {}", id);
        Question question = questionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + id));

        question.setQuestionText(questionRequest.getQuestionText());

        // Validate and update question type
        try {
            question.setQuestionType(QuestionType.valueOf(questionRequest.getQuestionType().toUpperCase()));
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid question type. Allowed types: RATING, TEXT");
        }

        question.setQuestionOrder(questionRequest.getQuestionOrder() != null ? questionRequest.getQuestionOrder() : question.getQuestionOrder());

        // Update feedback form if provided
        if (!question.getFeedbackForm().getId().equals(questionRequest.getFeedbackFormId())) {
            FeedbackForm feedbackForm = feedbackFormRepository.findById(questionRequest.getFeedbackFormId())
                    .orElseThrow(() -> new RuntimeException("Feedback form not found with id: " + questionRequest.getFeedbackFormId()));
            question.setFeedbackForm(feedbackForm);
        }

        question = questionRepository.save(question);
        return convertToResponse(question);
    }

    @Override
    public void deleteQuestion(Long id) {
        log.info("Deleting question: {}", id);
        if (!questionRepository.existsById(id)) {
            throw new RuntimeException("Question not found with id: " + id);
        }
        questionRepository.deleteById(id);
    }

    private QuestionResponse convertToResponse(Question question) {
        QuestionResponse response = new QuestionResponse();
        response.setId(question.getId());
        response.setQuestionText(question.getQuestionText());
        response.setQuestionType(question.getQuestionType().name());
        response.setFeedbackFormId(question.getFeedbackForm().getId());
        response.setFeedbackFormTitle(question.getFeedbackForm().getTitle());
        response.setQuestionOrder(question.getQuestionOrder());
        return response;
    }
}

