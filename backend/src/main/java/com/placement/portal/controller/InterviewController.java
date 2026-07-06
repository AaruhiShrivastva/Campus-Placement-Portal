package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.InterviewResponse;
import com.placement.portal.dto.request.InterviewRequest;
import com.placement.portal.dto.request.FeedbackRequest;
import com.placement.portal.entity.Interview;
import com.placement.portal.entity.InterviewStatus;
import com.placement.portal.mapper.InterviewMapper;
import com.placement.portal.service.InterviewService;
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
 * Interview Controller.
 * Handles interview scheduling and management endpoints.
 */
@RestController
@RequestMapping("/api/interviews")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Interviews", description = "Interview scheduling and management endpoints")
public class InterviewController {

    private final InterviewService interviewService;
    private final InterviewMapper interviewMapper;

    @PostMapping
    @Operation(summary = "Schedule new interview")
    public ResponseEntity<ApiResponse<InterviewResponse>> scheduleInterview(
            @Valid @RequestBody InterviewRequest request) {
        log.info("Scheduling interview for application ID: {}", request.getApplicationId());
        Interview interview = Interview.builder()
                .scheduledTime(request.getScheduledTime())
                .location(request.getLocation())
                .build();
        Interview created = interviewService.scheduleInterview(interview);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<InterviewResponse>builder()
                        .success(true)
                        .message("Interview scheduled successfully")
                        .data(interviewMapper.toResponse(created))
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get interview by ID")
    public ResponseEntity<ApiResponse<InterviewResponse>> getInterviewById(@PathVariable Long id) {
        log.info("Fetching interview with ID: {}", id);
        return interviewService.getInterviewById(id)
                .map(interview -> ResponseEntity.ok(ApiResponse.<InterviewResponse>builder()
                        .success(true)
                        .message("Interview retrieved successfully")
                        .data(interviewMapper.toResponse(interview))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all interviews with pagination")
    public ResponseEntity<ApiResponse<Page<InterviewResponse>>> getAllInterviews(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching all interviews");
        Pageable pageable = PageRequest.of(page, size);
        Page<InterviewResponse> interviews = interviewService.getAllInterviews(pageable)
                .map(interviewMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<InterviewResponse>>builder()
                .success(true)
                .message("Interviews retrieved successfully")
                .data(interviews)
                .build());
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get interviews by student ID")
    public ResponseEntity<ApiResponse<Page<InterviewResponse>>> getInterviewsByStudentId(
            @PathVariable Long studentId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching interviews for student ID: {}", studentId);
        Pageable pageable = PageRequest.of(page, size);
        Page<InterviewResponse> interviews = interviewService.getInterviewsByStudentId(studentId, pageable)
                .map(interviewMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<InterviewResponse>>builder()
                .success(true)
                .message("Interviews retrieved successfully")
                .data(interviews)
                .build());
    }

    @PutMapping("/{id}/feedback")
    @Operation(summary = "Add feedback to interview")
    public ResponseEntity<ApiResponse<InterviewResponse>> addFeedback(
            @PathVariable Long id,
            @Valid @RequestBody FeedbackRequest request) {
        log.info("Adding feedback to interview ID: {}", id);
        Interview updated = interviewService.addFeedback(id, request.getFeedback(), request.getRating());
        return ResponseEntity.ok(ApiResponse.<InterviewResponse>builder()
                .success(true)
                .message("Feedback added successfully")
                .data(interviewMapper.toResponse(updated))
                .build());
    }

    @PutMapping("/{id}/complete")
    @Operation(summary = "Complete interview")
    public ResponseEntity<ApiResponse<InterviewResponse>> completeInterview(@PathVariable Long id) {
        log.info("Completing interview with ID: {}", id);
        Interview completed = interviewService.completeInterview(id);
        return ResponseEntity.ok(ApiResponse.<InterviewResponse>builder()
                .success(true)
                .message("Interview completed successfully")
                .data(interviewMapper.toResponse(completed))
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete interview")
    public ResponseEntity<ApiResponse<Void>> deleteInterview(@PathVariable Long id) {
        log.info("Deleting interview with ID: {}", id);
        interviewService.deleteInterview(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Interview deleted successfully")
                .build());
    }
}
