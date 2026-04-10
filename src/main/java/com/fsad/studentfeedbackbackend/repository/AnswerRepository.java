package com.fsad.studentfeedbackbackend.repository;

import com.fsad.studentfeedbackbackend.entity.FeedbackAnswer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * Repository for FeedbackAnswer entity.
 */
@Repository
public interface AnswerRepository extends JpaRepository<FeedbackAnswer, Long> {
    List<FeedbackAnswer> findByQuestion_Id(Long questionId);
    List<FeedbackAnswer> findBySubmission_Id(Long submissionId);
}

