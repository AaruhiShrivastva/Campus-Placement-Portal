package com.placement.portal;

import com.placement.portal.entity.*;
import com.placement.portal.repository.*;
import com.placement.portal.service.*;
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

import java.time.LocalDateTime;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Tests for Application Service.
 * Tests application creation, status updates, and retrieval.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("ApplicationService Integration Tests")
class ApplicationServiceIntegrationTest {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private JobService jobService;

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private ApplicationRepository applicationRepository;

    private User studentUser;
    private Student student;
    private Company company;
    private Job job;
    private Resume resume;

    @BeforeEach
    void setUp() {
        applicationRepository.deleteAll();
        resumeRepository.deleteAll();
        jobRepository.deleteAll();
        studentRepository.deleteAll();
        companyRepository.deleteAll();
        userRepository.deleteAll();

        // Create student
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

        // Create company
        company = Company.builder()
                .name("Tech Corp")
                .description("Tech company")
                .website("https://techcorp.com")
                .email("hr@techcorp.com")
                .industry("IT")
                .jobs(new ArrayList<>())
                .recruiters(new ArrayList<>())
                .build();
        companyRepository.save(company);

        // Create job
        job = Job.builder()
                .company(company)
                .title("Software Engineer")
                .description("Senior software engineer role")
                .requirements("Java, Spring Boot")
                .location("NYC")
                .salaryRange("100k-150k")
                .jobType(JobType.FULL_TIME)
                .status(JobStatus.OPEN)
                .applications(new ArrayList<>())
                .build();
        jobRepository.save(job);

        // Create resume
        resume = Resume.builder()
                .student(student)
                .title("My Resume")
                .fileUrl("https://example.com/resume.pdf")
                .isDefault(true)
                .build();
        resumeRepository.save(resume);
    }

    @Test
    @DisplayName("Should create application successfully")
    void testCreateApplication() {
        Application application = Application.builder()
                .student(student)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .coverLetter("I am interested in this role")
                .interviews(new ArrayList<>())
                .build();

        Application created = applicationService.createApplication(application);

        assertNotNull(created.getId());
        assertEquals(ApplicationStatus.APPLIED, created.getStatus());
    }

    @Test
    @DisplayName("Should throw exception for duplicate application")
    void testDuplicateApplication() {
        Application application = Application.builder()
                .student(student)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .coverLetter("I am interested")
                .interviews(new ArrayList<>())
                .build();

        applicationService.createApplication(application);

        Application duplicate = Application.builder()
                .student(student)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .coverLetter("Another application")
                .interviews(new ArrayList<>())
                .build();

        assertThrows(IllegalArgumentException.class, 
                () -> applicationService.createApplication(duplicate));
    }

    @Test
    @DisplayName("Should update application status")
    void testUpdateApplicationStatus() {
        Application application = Application.builder()
                .student(student)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .interviews(new ArrayList<>())
                .build();

        Application created = applicationService.createApplication(application);
        Application updated = applicationService.updateApplicationStatus(
                created.getId(), ApplicationStatus.SHORTLISTED);

        assertEquals(ApplicationStatus.SHORTLISTED, updated.getStatus());
    }

    @Test
    @DisplayName("Should retrieve applications by student")
    void testGetApplicationsByStudent() {
        Application application = Application.builder()
                .student(student)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .interviews(new ArrayList<>())
                .build();

        applicationService.createApplication(application);

        Pageable pageable = PageRequest.of(0, 10);
        Page<Application> results = applicationService.getApplicationsByStudentId(
                student.getId(), pageable);

        assertEquals(1, results.getTotalElements());
    }

    @Test
    @DisplayName("Should delete application successfully")
    void testDeleteApplication() {
        Application application = Application.builder()
                .student(student)
                .job(job)
                .resume(resume)
                .status(ApplicationStatus.APPLIED)
                .interviews(new ArrayList<>())
                .build();

        Application created = applicationService.createApplication(application);
        Long appId = created.getId();

        applicationService.deleteApplication(appId);

        assertTrue(applicationService.getApplicationById(appId).isEmpty());
    }
}
