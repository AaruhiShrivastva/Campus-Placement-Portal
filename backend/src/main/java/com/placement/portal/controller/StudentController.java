package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.StudentResponse;
import com.placement.portal.dto.request.StudentUpdateRequest;
import com.placement.portal.entity.Student;
import com.placement.portal.mapper.StudentMapper;
import com.placement.portal.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Student Controller.
 * Handles student-related REST endpoints.
 */
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Students", description = "Student management endpoints")
public class StudentController {

    private final StudentService studentService;
    private final StudentMapper studentMapper;

    @GetMapping("/{id}")
    @Operation(summary = "Get student by ID")
    public ResponseEntity<ApiResponse<StudentResponse>> getStudentById(@PathVariable Long id) {
        log.info("Fetching student with ID: {}", id);
        return studentService.getStudentById(id)
                .map(student -> ResponseEntity.ok(ApiResponse.<StudentResponse>builder()
                        .success(true)
                        .message("Student retrieved successfully")
                        .data(studentMapper.toResponse(student))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all students with pagination")
    public ResponseEntity<ApiResponse<Page<StudentResponse>>> getAllStudents(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching all students - page: {}, size: {}", page, size);
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentResponse> students = studentService.getAllStudents(pageable)
                .map(studentMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<StudentResponse>>builder()
                .success(true)
                .message("Students retrieved successfully")
                .data(students)
                .build());
    }

    @GetMapping("/search")
    @Operation(summary = "Search students with filters")
    public ResponseEntity<ApiResponse<Page<StudentResponse>>> searchStudents(
            @RequestParam(required = false) String department,
            @RequestParam(required = false) Double minCgpa,
            @RequestParam(required = false) Integer graduationYear,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Searching students with filters");
        Pageable pageable = PageRequest.of(page, size);
        Page<StudentResponse> students = studentService.searchStudents(
                department, minCgpa, graduationYear, name, pageable)
                .map(studentMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<StudentResponse>>builder()
                .success(true)
                .message("Students retrieved successfully")
                .data(students)
                .build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update student")
    public ResponseEntity<ApiResponse<StudentResponse>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentUpdateRequest updateRequest) {
        log.info("Updating student with ID: {}", id);
        Student student = Student.builder()
                .department(updateRequest.getDepartment())
                .cgpa(updateRequest.getCgpa())
                .graduationYear(updateRequest.getGraduationYear())
                .phone(updateRequest.getPhone())
                .build();
        Student updated = studentService.updateStudent(id, student);
        return ResponseEntity.ok(ApiResponse.<StudentResponse>builder()
                .success(true)
                .message("Student updated successfully")
                .data(studentMapper.toResponse(updated))
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete student")
    public ResponseEntity<ApiResponse<Void>> deleteStudent(@PathVariable Long id) {
        log.info("Deleting student with ID: {}", id);
        studentService.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Student deleted successfully")
                .build());
    }
}
