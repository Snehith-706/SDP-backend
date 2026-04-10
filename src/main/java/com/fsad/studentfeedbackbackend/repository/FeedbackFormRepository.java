package com.fsad.studentfeedbackbackend.repository;

import com.fsad.studentfeedbackbackend.entity.FeedbackForm;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for FeedbackForm entity.
 */
@Repository
public interface FeedbackFormRepository extends JpaRepository<FeedbackForm, Long> {
}

