package com.fsad.studentfeedbackbackend.controller;

import com.fsad.studentfeedbackbackend.dto.LoginRequest;
import com.fsad.studentfeedbackbackend.dto.AuthResponse;
import com.fsad.studentfeedbackbackend.dto.RegisterRequest;
import com.fsad.studentfeedbackbackend.service.AuthService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controller for authentication endpoints.
 */
@Slf4j
@RestController
@RequestMapping("/api/auth")
@CrossOrigin(origins = "*", maxAge = 3600)
public class AuthController {

    @Autowired
    private AuthService authService;

    /**
     * Register a new user.
     */
    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest registerRequest) {
        log.info("Register request for email: {}", registerRequest.getEmail());
        AuthResponse response = authService.register(registerRequest);
        if (response.getType() == null || response.getType().isBlank()) {
            response.setType("Bearer");
        }
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Login user and get JWT token.
     */
    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest loginRequest) {
        log.info("Login request for email: {}", loginRequest.getEmail());
        AuthResponse response = authService.login(loginRequest);
        if (response.getType() == null || response.getType().isBlank()) {
            response.setType("Bearer");
        }
        return ResponseEntity.ok(response);
    }
}

