package com.placement.portal.service.impl;

import com.placement.portal.entity.Student;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.StudentRepository;
import com.placement.portal.service.StudentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of StudentService.
 *
 * Manages student entity operations with transaction support,
 * validation, and advanced search capabilities.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    @Override
    public Student createStudent(Student student) {
        log.info("Creating student with roll number: {}", student.getRollNumber());

        // Validate roll number is unique
        if (studentRepository.existsByRollNumber(student.getRollNumber())) {
            log.warn("Student with roll number {} already exists", student.getRollNumber());
            throw new IllegalArgumentException("Student with roll number " + student.getRollNumber() + " already exists");
        }

        // Validate CGPA if provided
        if (student.getCgpa() != null && (student.getCgpa() < 0.0 || student.getCgpa() > 10.0)) {
            log.warn("Invalid CGPA value: {}", student.getCgpa());
            throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0");
        }

        Student savedStudent = studentRepository.save(student);
        log.info("Student created successfully with ID: {}", savedStudent.getId());
        return savedStudent;
    }

    @Override
    public Student updateStudent(Long studentId, Student updatedStudent) {
        log.info("Updating student with ID: {}", studentId);

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        // Update phone
        if (updatedStudent.getPhone() != null && !updatedStudent.getPhone().isBlank()) {
            student.setPhone(updatedStudent.getPhone());
        }

        // Update department
        if (updatedStudent.getDepartment() != null && !updatedStudent.getDepartment().isBlank()) {
            student.setDepartment(updatedStudent.getDepartment());
        }

        // Update CGPA with validation
        if (updatedStudent.getCgpa() != null) {
            if (updatedStudent.getCgpa() < 0.0 || updatedStudent.getCgpa() > 10.0) {
                log.warn("Invalid CGPA value: {}", updatedStudent.getCgpa());
                throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0");
            }
            student.setCgpa(updatedStudent.getCgpa());
        }

        // Update graduation year
        if (updatedStudent.getGraduationYear() != null && updatedStudent.getGraduationYear() > 0) {
            student.setGraduationYear(updatedStudent.getGraduationYear());
        }

        Student saved = studentRepository.save(student);
        log.info("Student with ID {} updated successfully", studentId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Student> getStudentById(Long studentId) {
        log.debug("Fetching student by ID: {}", studentId);
        return studentRepository.findById(studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Student> getStudentByEmail(String email) {
        log.debug("Fetching student by email: {}", email);
        return studentRepository.findByUserEmail(email);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Student> getStudentByRollNumber(String rollNumber) {
        log.debug("Fetching student by roll number: {}", rollNumber);
        return studentRepository.findByRollNumber(rollNumber);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Student> getAllStudents(Pageable pageable) {
        log.debug("Fetching all students with pagination");
        return studentRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Student> searchStudents(String department, Double minCgpa, 
                                        Integer graduationYear, String name, Pageable pageable) {
        log.debug("Searching students with filters - department: {}, minCgpa: {}, graduationYear: {}, name: {}",
                department, minCgpa, graduationYear, name);
        
        return studentRepository.findStudentsWithFilters(department, minCgpa, graduationYear, name, pageable);
    }

    @Override
    public void deleteStudent(Long studentId) {
        log.info("Deleting student with ID: {}", studentId);

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        studentRepository.delete(student);
        log.info("Student with ID {} deleted successfully", studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByRollNumber(String rollNumber) {
        log.debug("Checking if student exists with roll number: {}", rollNumber);
        return studentRepository.existsByRollNumber(rollNumber);
    }

    @Override
    public Student updateCGPA(Long studentId, Double cgpa) {
        log.info("Updating CGPA for student ID {} to: {}", studentId, cgpa);

        // Validate CGPA
        if (cgpa < 0.0 || cgpa > 10.0) {
            log.warn("Invalid CGPA value: {}", cgpa);
            throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0");
        }

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        student.setCgpa(cgpa);
        Student saved = studentRepository.save(student);
        log.info("Student CGPA updated successfully");
        return saved;
    }

    @Override
    public Student updateAcademicInfo(Long studentId, String department, Double cgpa, Integer graduationYear) {
        log.info("Updating academic info for student ID: {}", studentId);

        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found with ID: " + studentId));

        if (department != null && !department.isBlank()) {
            student.setDepartment(department);
        }

        if (cgpa != null) {
            if (cgpa < 0.0 || cgpa > 10.0) {
                log.warn("Invalid CGPA value: {}", cgpa);
                throw new IllegalArgumentException("CGPA must be between 0.0 and 10.0");
            }
            student.setCgpa(cgpa);
        }

        if (graduationYear != null && graduationYear > 0) {
            student.setGraduationYear(graduationYear);
        }

        Student saved = studentRepository.save(student);
        log.info("Student academic info updated successfully");
        return saved;
    }
}
