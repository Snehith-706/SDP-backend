package com.fsad.studentfeedbackbackend.repository;

import com.fsad.studentfeedbackbackend.entity.FeedbackSubmission;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for FeedbackSubmission entity.
 */
@Repository
public interface FeedbackSubmissionRepository extends JpaRepository<FeedbackSubmission, Long> {
}

