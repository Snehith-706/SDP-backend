-- MySQL Database Initialization Script
-- Create the database
CREATE DATABASE IF NOT EXISTS student_feedback_db;
USE student_feedback_db;

-- Create users table
CREATE TABLE IF NOT EXISTS users (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL CHECK (role IN ('ADMIN', 'STUDENT'))
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create courses table
CREATE TABLE IF NOT EXISTS courses (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    course_name VARCHAR(255) NOT NULL,
    course_code VARCHAR(50) NOT NULL UNIQUE,
    description LONGTEXT
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create instructors table
CREATE TABLE IF NOT EXISTS instructors (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL UNIQUE,
    department VARCHAR(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create feedback_forms table
CREATE TABLE IF NOT EXISTS feedback_forms (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description LONGTEXT,
    active BOOLEAN NOT NULL DEFAULT TRUE,
    course_id BIGINT NOT NULL,
    instructor_id BIGINT NOT NULL,
    created_by_id BIGINT NOT NULL,
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    CONSTRAINT fk_feedback_form_course FOREIGN KEY (course_id) REFERENCES courses(id),
    CONSTRAINT fk_feedback_form_instructor FOREIGN KEY (instructor_id) REFERENCES instructors(id),
    CONSTRAINT fk_feedback_form_created_by FOREIGN KEY (created_by_id) REFERENCES users(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create questions table
CREATE TABLE IF NOT EXISTS questions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    question_text LONGTEXT NOT NULL,
    question_type VARCHAR(50) NOT NULL CHECK (question_type IN ('RATING', 'TEXT')),
    feedback_form_id BIGINT NOT NULL,
    question_order INT NOT NULL DEFAULT 0,
    CONSTRAINT fk_question_feedback_form FOREIGN KEY (feedback_form_id) REFERENCES feedback_forms(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create feedback_submissions table
CREATE TABLE IF NOT EXISTS feedback_submissions (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    student_id BIGINT NOT NULL,
    feedback_form_id BIGINT NOT NULL,
    submitted_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_submission_student FOREIGN KEY (student_id) REFERENCES users(id),
    CONSTRAINT fk_submission_feedback_form FOREIGN KEY (feedback_form_id) REFERENCES feedback_forms(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create feedback_answers table
CREATE TABLE IF NOT EXISTS feedback_answers (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    rating_answer INT,
    text_answer LONGTEXT,
    submission_id BIGINT NOT NULL,
    question_id BIGINT NOT NULL,
    CONSTRAINT fk_answer_submission FOREIGN KEY (submission_id) REFERENCES feedback_submissions(id) ON DELETE CASCADE,
    CONSTRAINT fk_answer_question FOREIGN KEY (question_id) REFERENCES questions(id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

-- Create indexes for better performance
CREATE INDEX idx_user_email ON users(email);
CREATE INDEX idx_course_code ON courses(course_code);
CREATE INDEX idx_instructor_email ON instructors(email);
CREATE INDEX idx_feedback_form_course ON feedback_forms(course_id);
CREATE INDEX idx_feedback_form_instructor ON feedback_forms(instructor_id);
CREATE INDEX idx_question_form ON questions(feedback_form_id);
CREATE INDEX idx_submission_student ON feedback_submissions(student_id);
CREATE INDEX idx_submission_form ON feedback_submissions(feedback_form_id);
CREATE INDEX idx_answer_submission ON feedback_answers(submission_id);
CREATE INDEX idx_answer_question ON feedback_answers(question_id);

