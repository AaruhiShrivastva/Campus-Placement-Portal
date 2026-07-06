package com.placement.portal.service.impl;

import com.placement.portal.dto.request.LoginRequest;
import com.placement.portal.dto.request.RegisterRecruiterRequest;
import com.placement.portal.dto.request.RegisterStudentRequest;
import com.placement.portal.dto.response.AuthResponse;
import com.placement.portal.entity.*;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.CompanyRepository;
import com.placement.portal.repository.UserRepository;
import com.placement.portal.service.AuthService;
import com.placement.portal.service.RecruiterService;
import com.placement.portal.service.StudentService;
import com.placement.portal.security.JwtTokenProvider;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

/**
 * Implementation of AuthService.
 *
 * Handles user authentication, student registration, and recruiter registration
 * with JWT token generation.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserRepository userRepository;
    private final CompanyRepository companyRepository;
    private final StudentService studentService;
    private final RecruiterService recruiterService;
    private final JwtTokenProvider jwtTokenProvider;
    private final PasswordEncoder passwordEncoder;

    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        log.info("Attempting login for user: {}", loginRequest.getEmail());

        try {
            // Authenticate with Spring Security
            Authentication authentication = authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(),
                            loginRequest.getPassword()
                    )
            );

            // Get authenticated user
            User user = (User) authentication.getPrincipal();

            // Generate JWT token
            String token = jwtTokenProvider.generateToken(user);

            log.info("User {} logged in successfully", loginRequest.getEmail());

            return AuthResponse.builder()
                    .success(true)
                    .message("Login successful")
                    .token(token)
                    .email(user.getEmail())
                    .name(user.getName())
                    .role(user.getRole().name())
                    .build();

        } catch (BadCredentialsException e) {
            log.warn("Invalid credentials for user: {}", loginRequest.getEmail());
            throw new IllegalArgumentException("Invalid email or password");
        }
    }

    @Override
    public AuthResponse registerStudent(RegisterStudentRequest registerRequest) {
        log.info("Registering new student: {}", registerRequest.getEmail());

        // Check if email already exists
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            log.warn("Email {} already exists", registerRequest.getEmail());
            throw new IllegalArgumentException("Email already exists");
        }

        // Check if roll number already exists
        if (studentService.existsByRollNumber(registerRequest.getRollNumber())) {
            log.warn("Roll number {} already exists", registerRequest.getRollNumber());
            throw new IllegalArgumentException("Roll number already exists");
        }

        // Create User
        User user = User.builder()
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .name(registerRequest.getName())
                .role(Role.STUDENT)
                .build();

        User savedUser = userRepository.save(user);
        log.debug("User created with ID: {}", savedUser.getId());

        // Create Student
        Student student = Student.builder()
                .user(savedUser)
                .rollNumber(registerRequest.getRollNumber())
                .department(registerRequest.getDepartment())
                .cgpa(registerRequest.getCgpa())
                .graduationYear(registerRequest.getGraduationYear())
                .phone(registerRequest.getPhone())
                .resumes(new ArrayList<>())
                .applications(new ArrayList<>())
                .build();

        studentService.createStudent(student);
        log.info("Student registered successfully: {}", registerRequest.getEmail());

        // Generate JWT token
        String token = jwtTokenProvider.generateToken(savedUser);

        return AuthResponse.builder()
                .success(true)
                .message("Student registration successful")
                .token(token)
                .email(savedUser.getEmail())
                .name(savedUser.getName())
                .role(savedUser.getRole().name())
                .build();
    }

    @Override
    public AuthResponse registerRecruiter(RegisterRecruiterRequest registerRequest) {
        log.info("Registering new recruiter: {}", registerRequest.getEmail());

        // Check if email already exists
        if (userRepository.existsByEmail(registerRequest.getEmail())) {
            log.warn("Email {} already exists", registerRequest.getEmail());
            throw new IllegalArgumentException("Email already exists");
        }

        // Get company
        Company company = companyRepository.findById(registerRequest.getCompanyId())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Company not found with ID: " + registerRequest.getCompanyId()));

        // Create User
        User user = User.builder()
                .email(registerRequest.getEmail())
                .password(passwordEncoder.encode(registerRequest.getPassword()))
                .name(registerRequest.getName())
                .role(Role.RECRUITER)
                .build();

        User savedUser = userRepository.save(user);
        log.debug("User created with ID: {}", savedUser.getId());

        // Create Recruiter
        Recruiter recruiter = Recruiter.builder()
                .user(savedUser)
                .company(company)
                .designation(registerRequest.getDesignation())
                .phone(registerRequest.getPhone())
                .build();

        recruiterService.createRecruiter(recruiter);
        log.info("Recruiter registered successfully: {}", registerRequest.getEmail());

        // Generate JWT token
        String token = jwtTokenProvider.generateToken(savedUser);

        return AuthResponse.builder()
                .success(true)
                .message("Recruiter registration successful")
                .token(token)
                .email(savedUser.getEmail())
                .name(savedUser.getName())
                .role(savedUser.getRole().name())
                .build();
    }
}
