package com.placement.portal.controller;

import com.placement.portal.dto.request.LoginRequest;
import com.placement.portal.dto.request.RegisterRecruiterRequest;
import com.placement.portal.dto.request.RegisterStudentRequest;
import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.AuthResponse;
import com.placement.portal.service.AuthService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Authentication Controller.
 * Handles user login and registration endpoints.
 */
@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Authentication", description = "User login and registration endpoints")
public class AuthController {

    private final AuthService authService;

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate user and get JWT token")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody LoginRequest loginRequest) {
        log.info("Login request for email: {}", loginRequest.getEmail());
        AuthResponse response = authService.login(loginRequest);
        return ResponseEntity.ok(ApiResponse.<AuthResponse>builder()
                .success(true)
                .message("Login successful")
                .data(response)
                .build());
    }

    @PostMapping("/register/student")
    @Operation(summary = "Student registration", description = "Register a new student account")
    public ResponseEntity<ApiResponse<AuthResponse>> registerStudent(
            @Valid @RequestBody RegisterStudentRequest registerRequest) {
        log.info("Student registration request for email: {}", registerRequest.getEmail());
        AuthResponse response = authService.registerStudent(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<AuthResponse>builder()
                        .success(true)
                        .message("Student registered successfully")
                        .data(response)
                        .build());
    }

    @PostMapping("/register/recruiter")
    @Operation(summary = "Recruiter registration", description = "Register a new recruiter account")
    public ResponseEntity<ApiResponse<AuthResponse>> registerRecruiter(
            @Valid @RequestBody RegisterRecruiterRequest registerRequest) {
        log.info("Recruiter registration request for email: {}", registerRequest.getEmail());
        AuthResponse response = authService.registerRecruiter(registerRequest);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<AuthResponse>builder()
                        .success(true)
                        .message("Recruiter registered successfully")
                        .data(response)
                        .build());
    }
}
