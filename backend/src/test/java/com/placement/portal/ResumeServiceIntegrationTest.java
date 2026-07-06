package com.placement.portal;

import com.placement.portal.entity.*;
import com.placement.portal.repository.*;
import com.placement.portal.service.ResumeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Tests for Resume Service.
 * Tests resume upload, retrieval, and default resume handling.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("ResumeService Integration Tests")
class ResumeServiceIntegrationTest {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private UserRepository userRepository;

    private User studentUser;
    private Student student;

    @BeforeEach
    void setUp() {
        resumeRepository.deleteAll();
        studentRepository.deleteAll();
        userRepository.deleteAll();

        studentUser = User.builder()
                .email("student@example.com")
                .password("password123")
                .name("Test Student")
                .role(Role.STUDENT)
                .build();
        userRepository.save(studentUser);

        student = Student.builder()
                .user(studentUser)
                .rollNumber("2021001")
                .department("CS")
                .cgpa(8.5)
                .graduationYear(2024)
                .resumes(new ArrayList<>())
                .applications(new ArrayList<>())
                .build();
        studentRepository.save(student);
    }

    @Test
    @DisplayName("Should upload resume successfully")
    void testUploadResume() {
        Resume resume = Resume.builder()
                .student(student)
                .title("My Resume")
                .fileUrl("https://example.com/resume.pdf")
                .build();

        Resume created = resumeService.uploadResume(resume);

        assertNotNull(created.getId());
        assertTrue(created.isDefault());
    }

    @Test
    @DisplayName("Should retrieve all resumes for student")
    void testGetResumesByStudentId() {
        Resume resume1 = Resume.builder()
                .student(student)
                .title("Resume 1")
                .fileUrl("https://example.com/resume1.pdf")
                .build();

        Resume resume2 = Resume.builder()
                .student(student)
                .title("Resume 2")
                .fileUrl("https://example.com/resume2.pdf")
                .build();

        resumeService.uploadResume(resume1);
        resumeService.uploadResume(resume2);

        List<Resume> resumes = resumeService.getResumesByStudentId(student.getId());

        assertEquals(2, resumes.size());
    }

    @Test
    @DisplayName("Should get default resume for student")
    void testGetDefaultResume() {
        Resume resume = Resume.builder()
                .student(student)
                .title("My Resume")
                .fileUrl("https://example.com/resume.pdf")
                .build();

        resumeService.uploadResume(resume);

        var defaultResume = resumeService.getDefaultResumeByStudentId(student.getId());

        assertTrue(defaultResume.isPresent());
        assertTrue(defaultResume.get().isDefault());
    }

    @Test
    @DisplayName("Should set resume as default")
    void testSetAsDefault() {
        Resume resume1 = Resume.builder()
                .student(student)
                .title("Resume 1")
                .fileUrl("https://example.com/resume1.pdf")
                .build();

        Resume resume2 = Resume.builder()
                .student(student)
                .title("Resume 2")
                .fileUrl("https://example.com/resume2.pdf")
                .build();

        Resume created1 = resumeService.uploadResume(resume1);
        Resume created2 = resumeService.uploadResume(resume2);

        Resume setDefault = resumeService.setAsDefault(created2.getId());

        assertTrue(setDefault.isDefault());
        assertFalse(resumeService.getResumeById(created1.getId()).get().isDefault());
    }

    @Test
    @DisplayName("Should delete resume successfully")
    void testDeleteResume() {
        Resume resume = Resume.builder()
                .student(student)
                .title("My Resume")
                .fileUrl("https://example.com/resume.pdf")
                .build();

        Resume created = resumeService.uploadResume(resume);
        Long resumeId = created.getId();

        resumeService.deleteResume(resumeId);

        assertTrue(resumeService.getResumeById(resumeId).isEmpty());
    }
}
