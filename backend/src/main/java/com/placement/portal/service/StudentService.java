package com.placement.portal.service;

import com.placement.portal.entity.Student;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Service interface for Student-related business logic.
 *
 * Responsibilities:
 * - Student CRUD operations
 * - Student retrieval by email, roll number
 * - Student filtering and search
 * - Student academic information management
 */
public interface StudentService {

    /**
     * Create a new student.
     *
     * @param student the student entity to create
     * @return the created student with ID
     * @throws IllegalArgumentException if roll number already exists
     */
    Student createStudent(Student student);

    /**
     * Update an existing student.
     *
     * @param studentId the ID of the student to update
     * @param student the updated student details
     * @return the updated student
     * @throws IllegalArgumentException if student not found
     */
    Student updateStudent(Long studentId, Student student);

    /**
     * Get student by ID.
     *
     * @param studentId the student ID
     * @return Optional containing the student if found
     */
    Optional<Student> getStudentById(Long studentId);

    /**
     * Get student by email.
     *
     * @param email the student's email
     * @return Optional containing the student if found
     */
    Optional<Student> getStudentByEmail(String email);

    /**
     * Get student by roll number.
     *
     * @param rollNumber the student's roll number
     * @return Optional containing the student if found
     */
    Optional<Student> getStudentByRollNumber(String rollNumber);

    /**
     * Get all students with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of students
     */
    Page<Student> getAllStudents(Pageable pageable);

    /**
     * Search students with multiple filters.
     *
     * @param department the department to filter (optional)
     * @param minCgpa the minimum CGPA to filter (optional)
     * @param graduationYear the graduation year to filter (optional)
     * @param name the student name to search (optional)
     * @param pageable pagination information
     * @return paginated list of filtered students
     */
    Page<Student> searchStudents(String department, Double minCgpa, 
                                  Integer graduationYear, String name, Pageable pageable);

    /**
     * Delete student by ID.
     *
     * @param studentId the student ID
     * @throws IllegalArgumentException if student not found
     */
    void deleteStudent(Long studentId);

    /**
     * Check if student exists by roll number.
     *
     * @param rollNumber the roll number to check
     * @return true if student with roll number exists
     */
    boolean existsByRollNumber(String rollNumber);

    /**
     * Update student CGPA.
     *
     * @param studentId the student ID
     * @param cgpa the new CGPA value
     * @return the updated student
     * @throws IllegalArgumentException if student not found or CGPA invalid
     */
    Student updateCGPA(Long studentId, Double cgpa);

    /**
     * Update student academic information.
     *
     * @param studentId the student ID
     * @param department the department
     * @param cgpa the CGPA
     * @param graduationYear the graduation year
     * @return the updated student
     * @throws IllegalArgumentException if student not found
     */
    Student updateAcademicInfo(Long studentId, String department, Double cgpa, Integer graduationYear);
}
