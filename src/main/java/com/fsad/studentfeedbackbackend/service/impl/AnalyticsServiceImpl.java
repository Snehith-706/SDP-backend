package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.AnalyticsResponse;
import com.fsad.studentfeedbackbackend.entity.FeedbackAnswer;
import com.fsad.studentfeedbackbackend.entity.Question;
import com.fsad.studentfeedbackbackend.entity.QuestionType;
import com.fsad.studentfeedbackbackend.repository.AnswerRepository;
import com.fsad.studentfeedbackbackend.repository.QuestionRepository;
import com.fsad.studentfeedbackbackend.service.AnalyticsService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Service implementation for Analytics operations.
 */
@Slf4j
@Service
public class AnalyticsServiceImpl implements AnalyticsService {

    @Autowired
    private QuestionRepository questionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Override
    public AnalyticsResponse getQuestionAnalytics(Long questionId) {
        log.info("Calculating analytics for question: {}", questionId);

        // Validate and fetch question
        Question question = questionRepository.findById(questionId)
                .orElseThrow(() -> new RuntimeException("Question not found with id: " + questionId));

        // Fetch all answers for this question
        List<FeedbackAnswer> answers = answerRepository.findByQuestion_Id(questionId);

        log.info("Found {} answers for question: {}", answers.size(), questionId);

        // Build response
        AnalyticsResponse.AnalyticsResponseBuilder builder = AnalyticsResponse.builder()
                .questionId(question.getId())
                .questionText(question.getQuestionText())
                .questionType(question.getQuestionType().name())
                .totalResponses((long) answers.size());

        // Calculate metrics based on question type
        if (question.getQuestionType() == QuestionType.RATING) {
            // Calculate average rating
            Double averageRating = answers.stream()
                    .filter(answer -> answer.getRatingAnswer() != null)
                    .mapToInt(FeedbackAnswer::getRatingAnswer)
                    .average()
                    .orElse(0.0);

            log.info("Average rating for question {}: {}", questionId, averageRating);
            builder.averageRating(averageRating);
        } else if (question.getQuestionType() == QuestionType.TEXT) {
            // Collect text comments (excluding nulls and empty strings)
            List<String> textComments = answers.stream()
                    .map(FeedbackAnswer::getTextAnswer)
                    .filter(text -> text != null && !text.trim().isEmpty())
                    .collect(Collectors.toList());

            log.info("Found {} text comments for question {}", textComments.size(), questionId);
            builder.textComments(textComments);
        }

        return builder.build();
    }
}

