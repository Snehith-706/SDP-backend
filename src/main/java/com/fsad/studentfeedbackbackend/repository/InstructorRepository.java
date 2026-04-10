package com.fsad.studentfeedbackbackend.repository;

import com.fsad.studentfeedbackbackend.entity.Instructor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Instructor entity.
 */
@Repository
public interface InstructorRepository extends JpaRepository<Instructor, Long> {
}

