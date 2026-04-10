package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.FeedbackFormRequest;
import com.fsad.studentfeedbackbackend.dto.FeedbackFormResponse;
import com.fsad.studentfeedbackbackend.entity.Course;
import com.fsad.studentfeedbackbackend.entity.FeedbackForm;
import com.fsad.studentfeedbackbackend.entity.Instructor;
import com.fsad.studentfeedbackbackend.entity.User;
import com.fsad.studentfeedbackbackend.repository.CourseRepository;
import com.fsad.studentfeedbackbackend.repository.FeedbackFormRepository;
import com.fsad.studentfeedbackbackend.repository.InstructorRepository;
import com.fsad.studentfeedbackbackend.repository.UserRepository;
import com.fsad.studentfeedbackbackend.service.FeedbackFormService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for FeedbackForm operations.
 */
@Slf4j
@Service
public class FeedbackFormServiceImpl implements FeedbackFormService {

    @Autowired
    private FeedbackFormRepository feedbackFormRepository;

    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public FeedbackFormResponse createFeedbackForm(FeedbackFormRequest feedbackFormRequest) {
        log.info("Creating feedback form: {}", feedbackFormRequest.getTitle());

        // Get authenticated user
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        if (authentication == null) {
            throw new RuntimeException("User not authenticated");
        }

        String email = authentication.getName();
        if (email == null || email.isEmpty()) {
            throw new RuntimeException("User email not found");
        }

        User createdBy = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // Validate and fetch course
        Course course = courseRepository.findById(feedbackFormRequest.getCourseId())
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + feedbackFormRequest.getCourseId()));

        // Validate and fetch instructor
        Instructor instructor = instructorRepository.findById(feedbackFormRequest.getInstructorId())
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + feedbackFormRequest.getInstructorId()));

        FeedbackForm feedbackForm = new FeedbackForm();
        feedbackForm.setTitle(feedbackFormRequest.getTitle());
        feedbackForm.setDescription(feedbackFormRequest.getDescription());
        feedbackForm.setActive(true);
        feedbackForm.setCourse(course);
        feedbackForm.setInstructor(instructor);
        feedbackForm.setCreatedBy(createdBy);
        feedbackForm.setCreatedAt(LocalDateTime.now());
        feedbackForm.setUpdatedAt(LocalDateTime.now());

        feedbackForm = feedbackFormRepository.save(feedbackForm);
        return convertToResponse(feedbackForm);
    }

    @Override
    public Optional<FeedbackFormResponse> getFeedbackFormById(Long id) {
        log.info("Fetching feedback form by id: {}", id);
        return feedbackFormRepository.findById(id).map(this::convertToResponse);
    }

    @Override
    public List<FeedbackFormResponse> getAllFeedbackForms() {
        log.info("Fetching all feedback forms");
        return feedbackFormRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public FeedbackFormResponse updateFeedbackForm(Long id, FeedbackFormRequest feedbackFormRequest) {
        log.info("Updating feedback form: {}", id);
        FeedbackForm feedbackForm = feedbackFormRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback form not found with id: " + id));

        feedbackForm.setTitle(feedbackFormRequest.getTitle());
        feedbackForm.setDescription(feedbackFormRequest.getDescription());
        feedbackForm.setUpdatedAt(LocalDateTime.now());

        // Update course if provided
        if (!feedbackForm.getCourse().getId().equals(feedbackFormRequest.getCourseId())) {
            Course course = courseRepository.findById(feedbackFormRequest.getCourseId())
                    .orElseThrow(() -> new RuntimeException("Course not found with id: " + feedbackFormRequest.getCourseId()));
            feedbackForm.setCourse(course);
        }

        // Update instructor if provided
        if (!feedbackForm.getInstructor().getId().equals(feedbackFormRequest.getInstructorId())) {
            Instructor instructor = instructorRepository.findById(feedbackFormRequest.getInstructorId())
                    .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + feedbackFormRequest.getInstructorId()));
            feedbackForm.setInstructor(instructor);
        }

        feedbackForm = feedbackFormRepository.save(feedbackForm);
        return convertToResponse(feedbackForm);
    }

    @Override
    public void deleteFeedbackForm(Long id) {
        log.info("Deleting feedback form: {}", id);
        if (!feedbackFormRepository.existsById(id)) {
            throw new RuntimeException("Feedback form not found with id: " + id);
        }
        feedbackFormRepository.deleteById(id);
    }

    private FeedbackFormResponse convertToResponse(FeedbackForm feedbackForm) {
        FeedbackFormResponse response = new FeedbackFormResponse();
        response.setId(feedbackForm.getId());
        response.setTitle(feedbackForm.getTitle());
        response.setDescription(feedbackForm.getDescription());
        response.setActive(feedbackForm.getActive());
        response.setCourseId(feedbackForm.getCourse().getId());
        response.setCourseName(feedbackForm.getCourse().getCourseName());
        response.setInstructorId(feedbackForm.getInstructor().getId());
        response.setInstructorName(feedbackForm.getInstructor().getName());
        response.setCreatedById(feedbackForm.getCreatedBy().getId());
        response.setCreatedByName(feedbackForm.getCreatedBy().getName());
        response.setCreatedAt(feedbackForm.getCreatedAt());
        response.setUpdatedAt(feedbackForm.getUpdatedAt());
        return response;
    }
}

