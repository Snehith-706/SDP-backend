package com.fsad.studentfeedbackbackend.repository;

import com.fsad.studentfeedbackbackend.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for Question entity.
 */
@Repository
public interface QuestionRepository extends JpaRepository<Question, Long> {
}

