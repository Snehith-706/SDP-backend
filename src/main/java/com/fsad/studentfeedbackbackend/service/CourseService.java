package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.CourseRequest;
import com.fsad.studentfeedbackbackend.dto.CourseResponse;
import com.fsad.studentfeedbackbackend.entity.Course;
import java.util.List;
import java.util.Optional;

/**
 * Service interface for Course operations.
 */
public interface CourseService {
    CourseResponse createCourse(CourseRequest courseRequest);
    Optional<CourseResponse> getCourseById(Long id);
    List<CourseResponse> getAllCourses();
    CourseResponse updateCourse(Long id, CourseRequest courseRequest);
    void deleteCourse(Long id);
}

