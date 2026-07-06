package com.placement.portal;

import com.placement.portal.entity.*;
import com.placement.portal.repository.*;
import com.placement.portal.service.StudentService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Tests for Student Service.
 * Tests student creation, search, filtering, and updates.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("StudentService Integration Tests")
class StudentServiceIntegrationTest {

    @Autowired
    private StudentService studentService;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    private User testUser;
    private Student testStudent;

    @BeforeEach
    void setUp() {
        studentRepository.deleteAll();
        userRepository.deleteAll();

        testUser = User.builder()
                .email("student@example.com")
                .password("password123")
                .name("Test Student")
                .role(Role.STUDENT)
                .build();
        userRepository.save(testUser);

        testStudent = Student.builder()
                .user(testUser)
                .rollNumber("2021001")
                .department("Computer Science")
                .cgpa(8.5)
                .graduationYear(2024)
                .phone("9876543210")
                .resumes(new ArrayList<>())
                .applications(new ArrayList<>())
                .build();
    }

    @Test
    @DisplayName("Should create a new student successfully")
    void testCreateStudent() {
        Student created = studentService.createStudent(testStudent);

        assertNotNull(created.getId());
        assertEquals("2021001", created.getRollNumber());
        assertEquals("Computer Science", created.getDepartment());
        assertEquals(8.5, created.getCgpa());
    }

    @Test
    @DisplayName("Should throw exception when roll number already exists")
    void testCreateStudentWithDuplicateRollNumber() {
        studentService.createStudent(testStudent);

        User anotherUser = User.builder()
                .email("another@example.com")
                .password("password456")
                .name("Another Student")
                .role(Role.STUDENT)
                .build();
        userRepository.save(anotherUser);

        Student duplicate = Student.builder()
                .user(anotherUser)
                .rollNumber("2021001")
                .department("Engineering")
                .cgpa(7.5)
                .graduationYear(2025)
                .build();

        assertThrows(IllegalArgumentException.class, () -> studentService.createStudent(duplicate));
    }

    @Test
    @DisplayName("Should throw exception when CGPA is invalid")
    void testCreateStudentWithInvalidCGPA() {
        testStudent.setCgpa(15.0);

        assertThrows(IllegalArgumentException.class, () -> studentService.createStudent(testStudent));
    }

    @Test
    @DisplayName("Should search students with filters")
    void testSearchStudents() {
        studentService.createStudent(testStudent);

        Pageable pageable = PageRequest.of(0, 10);
        Page<Student> results = studentService.searchStudents(
                "Computer Science", 8.0, 2024, "Test Student", pageable);

        assertEquals(1, results.getTotalElements());
        assertEquals("2021001", results.getContent().get(0).getRollNumber());
    }

    @Test
    @DisplayName("Should update student CGPA")
    void testUpdateCGPA() {
        Student created = studentService.createStudent(testStudent);

        Student updated = studentService.updateCGPA(created.getId(), 9.0);

        assertEquals(9.0, updated.getCgpa());
    }

    @Test
    @DisplayName("Should delete student successfully")
    void testDeleteStudent() {
        Student created = studentService.createStudent(testStudent);
        Long studentId = created.getId();

        studentService.deleteStudent(studentId);

        assertTrue(studentService.getStudentById(studentId).isEmpty());
    }
}
