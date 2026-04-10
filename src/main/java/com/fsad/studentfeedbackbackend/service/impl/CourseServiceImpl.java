package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.CourseRequest;
import com.fsad.studentfeedbackbackend.dto.CourseResponse;
import com.fsad.studentfeedbackbackend.entity.Course;
import com.fsad.studentfeedbackbackend.repository.CourseRepository;
import com.fsad.studentfeedbackbackend.service.CourseService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for Course operations.
 */
@Slf4j
@Service
public class CourseServiceImpl implements CourseService {

    @Autowired
    private CourseRepository courseRepository;

    @Override
    public CourseResponse createCourse(CourseRequest courseRequest) {
        log.info("Creating course: {}", courseRequest.getCourseName());

        // Check if course code already exists
        if (courseRepository.findAll().stream()
                .anyMatch(c -> c.getCourseCode().equalsIgnoreCase(courseRequest.getCourseCode()))) {
            throw new RuntimeException("Course code already exists");
        }

        Course course = new Course();
        course.setCourseName(courseRequest.getCourseName());
        course.setCourseCode(courseRequest.getCourseCode());
        course.setDescription(courseRequest.getDescription());

        course = courseRepository.save(course);
        return convertToResponse(course);
    }

    @Override
    public Optional<CourseResponse> getCourseById(Long id) {
        log.info("Fetching course by id: {}", id);
        return courseRepository.findById(id).map(this::convertToResponse);
    }

    @Override
    public List<CourseResponse> getAllCourses() {
        log.info("Fetching all courses");
        return courseRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public CourseResponse updateCourse(Long id, CourseRequest courseRequest) {
        log.info("Updating course: {}", id);
        Course course = courseRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Course not found with id: " + id));

        course.setCourseName(courseRequest.getCourseName());
        course.setDescription(courseRequest.getDescription());

        // Only update course code if it's different and not already in use
        if (!course.getCourseCode().equals(courseRequest.getCourseCode())) {
            if (courseRepository.findAll().stream()
                    .anyMatch(c -> c.getCourseCode().equalsIgnoreCase(courseRequest.getCourseCode()))) {
                throw new RuntimeException("Course code already exists");
            }
            course.setCourseCode(courseRequest.getCourseCode());
        }

        course = courseRepository.save(course);
        return convertToResponse(course);
    }

    @Override
    public void deleteCourse(Long id) {
        log.info("Deleting course: {}", id);
        if (!courseRepository.existsById(id)) {
            throw new RuntimeException("Course not found with id: " + id);
        }
        courseRepository.deleteById(id);
    }

    private CourseResponse convertToResponse(Course course) {
        CourseResponse response = new CourseResponse();
        response.setId(course.getId());
        response.setCourseName(course.getCourseName());
        response.setCourseCode(course.getCourseCode());
        response.setDescription(course.getDescription());
        return response;
    }
}

