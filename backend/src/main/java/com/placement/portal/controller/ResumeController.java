package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.ResumeResponse;
import com.placement.portal.entity.Resume;
import com.placement.portal.mapper.ResumeMapper;
import com.placement.portal.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Resume Controller.
 * Handles resume management endpoints.
 */
@RestController
@RequestMapping("/api/resumes")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Resumes", description = "Resume management endpoints")
public class ResumeController {

    private final ResumeService resumeService;
    private final ResumeMapper resumeMapper;

    @PostMapping
    @Operation(summary = "Upload new resume")
    public ResponseEntity<ApiResponse<ResumeResponse>> uploadResume(
            @RequestParam Long studentId,
            @RequestParam String title,
            @RequestParam String fileUrl) {
        log.info("Uploading resume for student ID: {}", studentId);
        Resume resume = Resume.builder()
                .title(title)
                .fileUrl(fileUrl)
                .build();
        Resume created = resumeService.uploadResume(resume);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<ResumeResponse>builder()
                        .success(true)
                        .message("Resume uploaded successfully")
                        .data(resumeMapper.toResponse(created))
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get resume by ID")
    public ResponseEntity<ApiResponse<ResumeResponse>> getResumeById(@PathVariable Long id) {
        log.info("Fetching resume with ID: {}", id);
        return resumeService.getResumeById(id)
                .map(resume -> ResponseEntity.ok(ApiResponse.<ResumeResponse>builder()
                        .success(true)
                        .message("Resume retrieved successfully")
                        .data(resumeMapper.toResponse(resume))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get all resumes by student ID")
    public ResponseEntity<ApiResponse<List<ResumeResponse>>> getResumesByStudentId(
            @PathVariable Long studentId) {
        log.info("Fetching resumes for student ID: {}", studentId);
        List<ResumeResponse> resumes = resumeService.getResumesByStudentId(studentId)
                .stream()
                .map(resumeMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(ApiResponse.<List<ResumeResponse>>builder()
                .success(true)
                .message("Resumes retrieved successfully")
                .data(resumes)
                .build());
    }

    @GetMapping("/student/{studentId}/default")
    @Operation(summary = "Get default resume by student ID")
    public ResponseEntity<ApiResponse<ResumeResponse>> getDefaultResumeByStudentId(
            @PathVariable Long studentId) {
        log.info("Fetching default resume for student ID: {}", studentId);
        return resumeService.getDefaultResumeByStudentId(studentId)
                .map(resume -> ResponseEntity.ok(ApiResponse.<ResumeResponse>builder()
                        .success(true)
                        .message("Default resume retrieved successfully")
                        .data(resumeMapper.toResponse(resume))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/set-default")
    @Operation(summary = "Set resume as default")
    public ResponseEntity<ApiResponse<ResumeResponse>> setAsDefault(@PathVariable Long id) {
        log.info("Setting resume {} as default", id);
        Resume updated = resumeService.setAsDefault(id);
        return ResponseEntity.ok(ApiResponse.<ResumeResponse>builder()
                .success(true)
                .message("Resume set as default successfully")
                .data(resumeMapper.toResponse(updated))
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete resume")
    public ResponseEntity<ApiResponse<Void>> deleteResume(@PathVariable Long id) {
        log.info("Deleting resume with ID: {}", id);
        resumeService.deleteResume(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Resume deleted successfully")
                .build());
    }
}
