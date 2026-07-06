package com.placement.portal.service;

import com.placement.portal.dto.request.LoginRequest;
import com.placement.portal.dto.request.RegisterRecruiterRequest;
import com.placement.portal.dto.request.RegisterStudentRequest;
import com.placement.portal.dto.response.AuthResponse;

/**
 * Service interface for Authentication operations.
 *
 * Responsibilities:
 * - User login and JWT token generation
 * - Student registration
 * - Recruiter registration
 * - Token validation
 */
public interface AuthService {

    /**
     * Authenticate user and generate JWT token.
     *
     * @param loginRequest email and password
     * @return AuthResponse with JWT token
     * @throws IllegalArgumentException if credentials are invalid
     */
    AuthResponse login(LoginRequest loginRequest);

    /**
     * Register a new student.
     *
     * @param registerRequest student registration details
     * @return AuthResponse with JWT token
     * @throws IllegalArgumentException if email or roll number already exists
     */
    AuthResponse registerStudent(RegisterStudentRequest registerRequest);

    /**
     * Register a new recruiter.
     *
     * @param registerRequest recruiter registration details
     * @return AuthResponse with JWT token
     * @throws IllegalArgumentException if email or company not found
     */
    AuthResponse registerRecruiter(RegisterRecruiterRequest registerRequest);
}
