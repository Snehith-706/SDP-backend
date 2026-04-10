package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.InstructorRequest;
import com.fsad.studentfeedbackbackend.dto.InstructorResponse;
import com.fsad.studentfeedbackbackend.entity.Instructor;
import com.fsad.studentfeedbackbackend.repository.InstructorRepository;
import com.fsad.studentfeedbackbackend.service.InstructorService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for Instructor operations.
 */
@Slf4j
@Service
public class InstructorServiceImpl implements InstructorService {

    @Autowired
    private InstructorRepository instructorRepository;

    @Override
    public InstructorResponse createInstructor(InstructorRequest instructorRequest) {
        log.info("Creating instructor: {}", instructorRequest.getEmail());

        // Check if email already exists
        if (instructorRepository.findAll().stream()
                .anyMatch(i -> i.getEmail().equalsIgnoreCase(instructorRequest.getEmail()))) {
            throw new RuntimeException("Email already registered");
        }

        Instructor instructor = new Instructor();
        instructor.setName(instructorRequest.getName());
        instructor.setEmail(instructorRequest.getEmail());
        instructor.setDepartment(instructorRequest.getDepartment());

        instructor = instructorRepository.save(instructor);
        return convertToResponse(instructor);
    }

    @Override
    public Optional<InstructorResponse> getInstructorById(Long id) {
        log.info("Fetching instructor by id: {}", id);
        return instructorRepository.findById(id).map(this::convertToResponse);
    }

    @Override
    public List<InstructorResponse> getAllInstructors() {
        log.info("Fetching all instructors");
        return instructorRepository.findAll().stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public InstructorResponse updateInstructor(Long id, InstructorRequest instructorRequest) {
        log.info("Updating instructor: {}", id);
        Instructor instructor = instructorRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Instructor not found with id: " + id));

        instructor.setName(instructorRequest.getName());
        instructor.setDepartment(instructorRequest.getDepartment());

        // Only update email if it's different and not already in use
        if (!instructor.getEmail().equals(instructorRequest.getEmail())) {
            if (instructorRepository.findAll().stream()
                    .anyMatch(i -> i.getEmail().equalsIgnoreCase(instructorRequest.getEmail()))) {
                throw new RuntimeException("Email already registered");
            }
            instructor.setEmail(instructorRequest.getEmail());
        }

        instructor = instructorRepository.save(instructor);
        return convertToResponse(instructor);
    }

    @Override
    public void deleteInstructor(Long id) {
        log.info("Deleting instructor: {}", id);
        if (!instructorRepository.existsById(id)) {
            throw new RuntimeException("Instructor not found with id: " + id);
        }
        instructorRepository.deleteById(id);
    }

    private InstructorResponse convertToResponse(Instructor instructor) {
        InstructorResponse response = new InstructorResponse();
        response.setId(instructor.getId());
        response.setName(instructor.getName());
        response.setEmail(instructor.getEmail());
        response.setDepartment(instructor.getDepartment());
        return response;
    }
}

