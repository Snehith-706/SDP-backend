package com.fsad.studentfeedbackbackend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * FeedbackAnswer entity representing answers to feedback questions.
 */
@Entity
@Table(name = "feedback_answers")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackAnswer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private Integer ratingAnswer;

    @Column(columnDefinition = "TEXT")
    private String textAnswer;

    @ManyToOne
    @JoinColumn(name = "submission_id", nullable = false)
    private FeedbackSubmission submission;

    @ManyToOne
    @JoinColumn(name = "question_id", nullable = false)
    private Question question;
}

