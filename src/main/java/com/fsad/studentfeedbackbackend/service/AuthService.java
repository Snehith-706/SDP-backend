package com.fsad.studentfeedbackbackend.service;

import com.fsad.studentfeedbackbackend.dto.LoginRequest;
import com.fsad.studentfeedbackbackend.dto.AuthResponse;
import com.fsad.studentfeedbackbackend.dto.RegisterRequest;

/**
 * Service interface for authentication operations.
 */
public interface AuthService {
    AuthResponse register(RegisterRequest registerRequest);
    AuthResponse login(LoginRequest loginRequest);
}

