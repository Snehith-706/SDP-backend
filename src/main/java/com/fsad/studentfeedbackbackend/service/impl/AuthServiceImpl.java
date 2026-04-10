package com.fsad.studentfeedbackbackend.service.impl;

import com.fsad.studentfeedbackbackend.dto.LoginRequest;
import com.fsad.studentfeedbackbackend.dto.AuthResponse;
import com.fsad.studentfeedbackbackend.dto.RegisterRequest;
import com.fsad.studentfeedbackbackend.entity.Role;
import com.fsad.studentfeedbackbackend.entity.User;
import com.fsad.studentfeedbackbackend.repository.UserRepository;
import com.fsad.studentfeedbackbackend.security.JwtUtil;
import com.fsad.studentfeedbackbackend.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Locale;

/**
 * Service implementation for authentication operations.
 */
@Slf4j
@Service
public class AuthServiceImpl implements AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

    @Autowired
    private JwtUtil jwtUtil;

    @Override
    public AuthResponse register(RegisterRequest registerRequest) {
        String normalizedEmail = registerRequest.getEmail().trim().toLowerCase(Locale.ROOT);

        // Check if email already exists
        if (userRepository.existsByEmail(normalizedEmail)) {
            throw new IllegalArgumentException("Email already registered");
        }

        // Create new user
        User user = new User();
        user.setName(registerRequest.getName().trim());
        user.setEmail(normalizedEmail);
        user.setPassword(passwordEncoder.encode(registerRequest.getPassword()));
        String normalizedRole = String.valueOf(registerRequest.getRole()).trim().toUpperCase();
        if ("ADMINISTRATOR".equals(normalizedRole)) {
            normalizedRole = "ADMIN";
        }
        try {
            user.setRole(Role.valueOf(normalizedRole));
        } catch (IllegalArgumentException ex) {
            throw new IllegalArgumentException("Invalid role. Use STUDENT or ADMIN.");
        }

        // Save user
        user = userRepository.save(user);

        // Generate token
        String token = jwtUtil.generateTokenFromEmail(user.getEmail());

        // Return response
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(token);
        authResponse.setId(user.getId());
        authResponse.setName(user.getName());
        authResponse.setEmail(user.getEmail());
        authResponse.setRole(user.getRole().name());
        authResponse.setType("Bearer");

        return authResponse;
    }

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        String normalizedEmail = loginRequest.getEmail().trim().toLowerCase(Locale.ROOT);
        String requestedRole = loginRequest.getRole() == null
                ? ""
                : loginRequest.getRole().trim().toUpperCase(Locale.ROOT);

        // Authenticate user
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        normalizedEmail,
                        loginRequest.getPassword()
                )
        );

        // Get user from database
        User user = userRepository.findByEmail(normalizedEmail)
                .orElseThrow(() -> new IllegalArgumentException("User not found"));

        if (!requestedRole.isBlank() && !user.getRole().name().equals(requestedRole)) {
            throw new IllegalArgumentException("This account is " + user.getRole().name() + ". Please use the correct login portal.");
        }

        // Generate token
        String token = jwtUtil.generateToken(authentication);

        // Return response
        AuthResponse authResponse = new AuthResponse();
        authResponse.setToken(token);
        authResponse.setId(user.getId());
        authResponse.setName(user.getName());
        authResponse.setEmail(user.getEmail());
        authResponse.setRole(user.getRole().name());
        authResponse.setType("Bearer");

        return authResponse;
    }
}

