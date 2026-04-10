package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.QuestionRequest;
import com.fsad.studentfeedbackbackend.dto.QuestionResponse;
import com.fsad.studentfeedbackbackend.service.QuestionService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for question management endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/questions")
@CrossOrigin(origins = "*", maxAge = 3600)
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    /**
     * Create a new question.
     */
    @PostMapping
    public ResponseEntity<QuestionResponse> createQuestion(@Valid @RequestBody QuestionRequest questionRequest) {
        log.info("Creating question for feedback form: {}", questionRequest.getFeedbackFormId());
        QuestionResponse response = questionService.createQuestion(questionRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all questions.
     */
    @GetMapping
    public ResponseEntity<List<QuestionResponse>> getAllQuestions() {
        log.info("Fetching all questions");
        List<QuestionResponse> questions = questionService.getAllQuestions();
        return ResponseEntity.ok(questions);
    }

    /**
     * Get question by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<QuestionResponse> getQuestionById(@PathVariable Long id) {
        log.info("Fetching question by id: {}", id);
        return questionService.getQuestionById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Get questions by feedback form ID.
     */
    @GetMapping("/form/{formId}")
    public ResponseEntity<List<QuestionResponse>> getQuestionsByFeedbackFormId(@PathVariable Long formId) {
        log.info("Fetching questions for feedback form: {}", formId);
        List<QuestionResponse> questions = questionService.getQuestionsByFeedbackFormId(formId);
        return ResponseEntity.ok(questions);
    }

    /**
     * Update a question.
     */
    @PutMapping("/{id}")
    public ResponseEntity<QuestionResponse> updateQuestion(@PathVariable Long id, @Valid @RequestBody QuestionRequest questionRequest) {
        log.info("Updating question: {}", id);
        QuestionResponse response = questionService.updateQuestion(id, questionRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a question.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteQuestion(@PathVariable Long id) {
        log.info("Deleting question: {}", id);
        questionService.deleteQuestion(id);
        return ResponseEntity.noContent().build();
    }
}

