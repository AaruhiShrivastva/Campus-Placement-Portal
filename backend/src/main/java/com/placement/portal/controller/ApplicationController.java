package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.ApplicationResponse;
import com.placement.portal.dto.request.ApplicationRequest;
import com.placement.portal.dto.request.ApplicationStatusUpdateRequest;
import com.placement.portal.entity.Application;
import com.placement.portal.entity.ApplicationStatus;
import com.placement.portal.mapper.ApplicationMapper;
import com.placement.portal.service.ApplicationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Application Controller.
 * Handles job application management endpoints.
 */
@RestController
@RequestMapping("/api/applications")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Applications", description = "Job application management endpoints")
public class ApplicationController {

    private final ApplicationService applicationService;
    private final ApplicationMapper applicationMapper;

    @PostMapping
    @Operation(summary = "Create new application")
    public ResponseEntity<ApiResponse<ApplicationResponse>> createApplication(
            @Valid @RequestBody ApplicationRequest request) {
        log.info("Creating application for student ID: {}", request.getStudentId());
        // Note: In production, fetch entities from repositories first
        Application application = Application.builder()
                .status(ApplicationStatus.APPLIED)
                .coverLetter(request.getCoverLetter())
                .build();
        Application created = applicationService.createApplication(application);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ApplicationResponse>builder()
                        .success(true)
                        .message("Application created successfully")
                        .data(applicationMapper.toResponse(created))
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get application by ID")
    public ResponseEntity<ApiResponse<ApplicationResponse>> getApplicationById(@PathVariable Long id) {
        log.info("Fetching application with ID: {}", id);
        return applicationService.getApplicationById(id)
                .map(app -> ResponseEntity.ok(ApiResponse.<ApplicationResponse>builder()
                        .success(true)
                        .message("Application retrieved successfully")
                        .data(applicationMapper.toResponse(app))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all applications with pagination")
    public ResponseEntity<ApiResponse<Page<ApplicationResponse>>> getAllApplications(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching all applications");
        Pageable pageable = PageRequest.of(page, size);
        Page<ApplicationResponse> applications = applicationService.getAllApplications(pageable)
                .map(applicationMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<ApplicationResponse>>builder()
                .success(true)
                .message("Applications retrieved successfully")
                .data(applications)
                .build());
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get applications by student ID")
    public ResponseEntity<ApiResponse<Page<ApplicationResponse>>> getApplicationsByStudentId(
            @PathVariable Long studentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching applications for student ID: {}", studentId);
        Pageable pageable = PageRequest.of(page, size);
        Page<ApplicationResponse> applications = applicationService.getApplicationsByStudentId(studentId, pageable)
                .map(applicationMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<ApplicationResponse>>builder()
                .success(true)
                .message("Applications retrieved successfully")
                .data(applications)
                .build());
    }

    @GetMapping("/job/{jobId}")
    @Operation(summary = "Get applications by job ID")
    public ResponseEntity<ApiResponse<Page<ApplicationResponse>>> getApplicationsByJobId(
            @PathVariable Long jobId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching applications for job ID: {}", jobId);
        Pageable pageable = PageRequest.of(page, size);
        Page<ApplicationResponse> applications = applicationService.getApplicationsByJobId(jobId, pageable)
                .map(applicationMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<ApplicationResponse>>builder()
                .success(true)
                .message("Applications retrieved successfully")
                .data(applications)
                .build());
    }

    @PutMapping("/{id}/status")
    @Operation(summary = "Update application status")
    public ResponseEntity<ApiResponse<ApplicationResponse>> updateApplicationStatus(
            @PathVariable Long id,
            @Valid @RequestBody ApplicationStatusUpdateRequest request) {
        log.info("Updating application status for ID: {} to: {}", id, request.getStatus());
        ApplicationStatus status = ApplicationStatus.valueOf(request.getStatus());
        Application updated = applicationService.updateApplicationStatus(id, status);
        return ResponseEntity.ok(ApiResponse.<ApplicationResponse>builder()
                .success(true)
                .message("Application status updated successfully")
                .data(applicationMapper.toResponse(updated))
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete application")
    public ResponseEntity<ApiResponse<Void>> deleteApplication(@PathVariable Long id) {
        log.info("Deleting application with ID: {}", id);
        applicationService.deleteApplication(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Application deleted successfully")
                .build());
    }
}
