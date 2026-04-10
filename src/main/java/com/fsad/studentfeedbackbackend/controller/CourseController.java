package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.CourseRequest;
import com.fsad.studentfeedbackbackend.dto.CourseResponse;
import com.fsad.studentfeedbackbackend.service.CourseService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Controller for course management endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/courses")
@CrossOrigin(origins = "*", maxAge = 3600)
public class CourseController {

    @Autowired
    private CourseService courseService;

    /**
     * Create a new course.
     */
    @PostMapping
    public ResponseEntity<CourseResponse> createCourse(@Valid @RequestBody CourseRequest courseRequest) {
        log.info("Creating course: {}", courseRequest.getCourseName());
        CourseResponse response = courseService.createCourse(courseRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Get all courses.
     */
    @GetMapping
    public ResponseEntity<List<CourseResponse>> getAllCourses() {
        log.info("Fetching all courses");
        List<CourseResponse> courses = courseService.getAllCourses();
        return ResponseEntity.ok(courses);
    }

    /**
     * Get course by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<CourseResponse> getCourseById(@PathVariable Long id) {
        log.info("Fetching course by id: {}", id);
        return courseService.getCourseById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * Update a course.
     */
    @PutMapping("/{id}")
    public ResponseEntity<CourseResponse> updateCourse(@PathVariable Long id, @Valid @RequestBody CourseRequest courseRequest) {
        log.info("Updating course: {}", id);
        CourseResponse response = courseService.updateCourse(id, courseRequest);
        return ResponseEntity.ok(response);
    }

    /**
     * Delete a course.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCourse(@PathVariable Long id) {
        log.info("Deleting course: {}", id);
        courseService.deleteCourse(id);
        return ResponseEntity.noContent().build();
    }
}

