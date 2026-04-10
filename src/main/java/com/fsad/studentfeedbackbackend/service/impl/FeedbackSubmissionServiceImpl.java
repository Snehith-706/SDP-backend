package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.AnswerRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackAnswerResponse;
import com.fsad.studentfeedbackbackend.dto.FeedbackSubmissionRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackSubmissionResponse;
import com.fsad.studentfeedbackbackend.entity.FeedbackAnswer;
import com.fsad.studentfeedbackbackend.entity.FeedbackForm;
import com.fsad.studentfeedbackbackend.entity.FeedbackSubmission;
import com.fsad.studentfeedbackbackend.entity.Question;
import com.fsad.studentfeedbackbackend.entity.User;
import com.fsad.studentfeedbackbackend.repository.AnswerRepository;
import com.fsad.studentfeedbackbackend.repository.FeedbackFormRepository;
import com.fsad.studentfeedbackbackend.repository.FeedbackSubmissionRepository;
import com.fsad.studentfeedbackbackend.repository.QuestionRepository;
import com.fsad.studentfeedbackbackend.repository.UserRepository;
import com.fsad.studentfeedbackbackend.service.FeedbackSubmissionService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for FeedbackSubmission operations.
 */
@Slf4j
@Service
public class FeedbackSubmissionServiceImpl implements FeedbackSubmissionService {

    @Autowired
    private FeedbackSubmissionRepository feedbackSubmissionRepository;

    @Autowired
    private AnswerRepository answerRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private FeedbackFormRepository feedbackFormRepository;

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    @Transactional
    public FeedbackSubmissionResponse submitFeedback(FeedbackSubmissionRequest request) {
        log.info("Submitting feedback for form: {} by student: {}", request.getFeedbackFormId(), request.getStudentId());

        // Validate student exists
        User student = userRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + request.getStudentId()));

        // Validate feedback form exists
        FeedbackForm feedbackForm = feedbackFormRepository.findById(request.getFeedbackFormId())
                .orElseThrow(() -> new RuntimeException("Feedback form not found with id: " + request.getFeedbackFormId()));

        // Create and save submission
        FeedbackSubmission submission = new FeedbackSubmission();
        submission.setStudent(student);
        submission.setFeedbackForm(feedbackForm);
        submission.setSubmittedAt(LocalDateTime.now());

        submission = feedbackSubmissionRepository.save(submission);

        // Save all answers
        List<FeedbackAnswer> savedAnswers = new java.util.ArrayList<>();
        for (AnswerRequest answerRequest : request.getAnswers()) {
            Question question = questionRepository.findById(answerRequest.getQuestionId())
                    .orElseThrow(() -> new RuntimeException("Question not found with id: " + answerRequest.getQuestionId()));

            // Validate that question belongs to this feedback form
            if (!question.getFeedbackForm().getId().equals(feedbackForm.getId())) {
                throw new RuntimeException("Question does not belong to the specified feedback form");
            }

            FeedbackAnswer answer = new FeedbackAnswer();
            answer.setSubmission(submission);
            answer.setQuestion(question);
            answer.setRatingAnswer(answerRequest.getRatingAnswer());
            answer.setTextAnswer(answerRequest.getTextAnswer());

            savedAnswers.add(answerRepository.save(answer));
        }

        return convertToResponse(submission, savedAnswers);
    }

    @Override
    public Optional<FeedbackSubmissionResponse> getSubmissionById(Long id) {
        log.info("Fetching feedback submission by id: {}", id);
        return feedbackSubmissionRepository.findById(id).map(submission -> {
            List<FeedbackAnswer> answers = answerRepository.findBySubmission_Id(id);
            return convertToResponse(submission, answers);
        });
    }

    @Override
    public List<FeedbackSubmissionResponse> getAllSubmissions() {
        log.info("Fetching all feedback submissions");
        return feedbackSubmissionRepository.findAll().stream()
                .map(submission -> {
                    List<FeedbackAnswer> answers = answerRepository.findBySubmission_Id(submission.getId());
                    return convertToResponse(submission, answers);
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<FeedbackSubmissionResponse> getSubmissionsByFeedbackFormId(Long formId) {
        log.info("Fetching submissions for feedback form: {}", formId);
        return feedbackSubmissionRepository.findAll().stream()
                .filter(s -> s.getFeedbackForm().getId().equals(formId))
                .map(submission -> {
                    List<FeedbackAnswer> answers = answerRepository.findBySubmission_Id(submission.getId());
                    return convertToResponse(submission, answers);
                })
                .collect(Collectors.toList());
    }

    @Override
    public List<FeedbackSubmissionResponse> getSubmissionsByStudentId(Long studentId) {
        log.info("Fetching submissions for student: {}", studentId);
        return feedbackSubmissionRepository.findAll().stream()
                .filter(s -> s.getStudent().getId().equals(studentId))
                .map(submission -> {
                    List<FeedbackAnswer> answers = answerRepository.findBySubmission_Id(submission.getId());
                    return convertToResponse(submission, answers);
                })
                .collect(Collectors.toList());
    }

    private FeedbackSubmissionResponse convertToResponse(FeedbackSubmission submission, List<FeedbackAnswer> answers) {
        FeedbackSubmissionResponse response = new FeedbackSubmissionResponse();
        response.setId(submission.getId());
        response.setStudentId(submission.getStudent().getId());
        response.setStudentName(submission.getStudent().getName());
        response.setFeedbackFormId(submission.getFeedbackForm().getId());
        response.setFeedbackFormTitle(submission.getFeedbackForm().getTitle());
        response.setSubmittedAt(submission.getSubmittedAt());

        List<FeedbackAnswerResponse> answerResponses = answers.stream()
                .map(answer -> new FeedbackAnswerResponse(
                        answer.getId(),
                        answer.getQuestion().getId(),
                        answer.getQuestion().getQuestionText(),
                        answer.getQuestion().getQuestionType().name(),
                        answer.getRatingAnswer(),
                        answer.getTextAnswer()
                ))
                .collect(Collectors.toList());

        response.setAnswers(answerResponses);
        return response;
    }
}

