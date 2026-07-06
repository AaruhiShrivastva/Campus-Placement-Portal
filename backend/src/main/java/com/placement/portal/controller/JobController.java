package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.JobResponse;
import com.placement.portal.dto.request.JobRequest;
import com.placement.portal.entity.Job;
import com.placement.portal.entity.JobStatus;
import com.placement.portal.entity.JobType;
import com.placement.portal.mapper.JobMapper;
import com.placement.portal.service.JobService;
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
 * Job Controller.
 * Handles job posting management endpoints.
 */
@RestController
@RequestMapping("/api/jobs")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Jobs", description = "Job posting management endpoints")
public class JobController {

    private final JobService jobService;
    private final JobMapper jobMapper;

    @PostMapping
    @Operation(summary = "Create new job posting")
    public ResponseEntity<ApiResponse<JobResponse>> createJob(
            @Valid @RequestBody JobRequest request) {
        log.info("Creating job: {}", request.getTitle());
        // Build job - company and other details from request
        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .requirements(request.getRequirements())
                .location(request.getLocation())
                .salaryRange(request.getSalaryRange())
                .jobType(request.getJobType() != null ? JobType.valueOf(request.getJobType()) : null)
                .build();
        Job created = jobService.createJob(job);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<JobResponse>builder()
                        .success(true)
                        .message("Job created successfully")
                        .data(jobMapper.toResponse(created))
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get job by ID")
    public ResponseEntity<ApiResponse<JobResponse>> getJobById(@PathVariable Long id) {
        log.info("Fetching job with ID: {}", id);
        return jobService.getJobById(id)
                .map(job -> ResponseEntity.ok(ApiResponse.<JobResponse>builder()
                        .success(true)
                        .message("Job retrieved successfully")
                        .data(jobMapper.toResponse(job))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all jobs with pagination")
    public ResponseEntity<ApiResponse<Page<JobResponse>>> getAllJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching all jobs");
        Pageable pageable = PageRequest.of(page, size);
        Page<JobResponse> jobs = jobService.getAllJobs(pageable)
                .map(jobMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<JobResponse>>builder()
                .success(true)
                .message("Jobs retrieved successfully")
                .data(jobs)
                .build());
    }

    @GetMapping("/search")
    @Operation(summary = "Search jobs with filters")
    public ResponseEntity<ApiResponse<Page<JobResponse>>> searchJobs(
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String jobType,
            @RequestParam(required = false) String status,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Searching jobs with filters");
        Pageable pageable = PageRequest.of(page, size);
        JobType jt = jobType != null ? JobType.valueOf(jobType) : null;
        JobStatus js = status != null ? JobStatus.valueOf(status) : null;
        Page<JobResponse> jobs = jobService.searchJobs(search, location, jt, js, pageable)
                .map(jobMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<JobResponse>>builder()
                .success(true)
                .message("Jobs retrieved successfully")
                .data(jobs)
                .build());
    }

    @GetMapping("/active")
    @Operation(summary = "Get active jobs")
    public ResponseEntity<ApiResponse<Page<JobResponse>>> getActiveJobs(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching active jobs");
        Pageable pageable = PageRequest.of(page, size);
        Page<JobResponse> jobs = jobService.getActiveJobs(pageable)
                .map(jobMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<JobResponse>>builder()
                .success(true)
                .message("Active jobs retrieved successfully")
                .data(jobs)
                .build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update job")
    public ResponseEntity<ApiResponse<JobResponse>> updateJob(
            @PathVariable Long id,
            @Valid @RequestBody JobRequest request) {
        log.info("Updating job with ID: {}", id);
        Job job = Job.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .requirements(request.getRequirements())
                .location(request.getLocation())
                .salaryRange(request.getSalaryRange())
                .jobType(request.getJobType() != null ? JobType.valueOf(request.getJobType()) : null)
                .build();
        Job updated = jobService.updateJob(id, job);
        return ResponseEntity.ok(ApiResponse.<JobResponse>builder()
                .success(true)
                .message("Job updated successfully")
                .data(jobMapper.toResponse(updated))
                .build());
    }

    @PutMapping("/{id}/close")
    @Operation(summary = "Close job posting")
    public ResponseEntity<ApiResponse<JobResponse>> closeJob(@PathVariable Long id) {
        log.info("Closing job with ID: {}", id);
        Job closed = jobService.closeJob(id);
        return ResponseEntity.ok(ApiResponse.<JobResponse>builder()
                .success(true)
                .message("Job closed successfully")
                .data(jobMapper.toResponse(closed))
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete job")
    public ResponseEntity<ApiResponse<Void>> deleteJob(@PathVariable Long id) {
        log.info("Deleting job with ID: {}", id);
        jobService.deleteJob(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Job deleted successfully")
                .build());
    }
}
