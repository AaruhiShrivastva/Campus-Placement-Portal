package com.placement.portal;

import com.placement.portal.entity.*;
import com.placement.portal.repository.*;
import com.placement.portal.service.JobService;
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
 * Integration Tests for Job Service.
 * Tests job creation, search, filtering, and status updates.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("JobService Integration Tests")
class JobServiceIntegrationTest {

    @Autowired
    private JobService jobService;

    @Autowired
    private CompanyService companyService;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private CompanyRepository companyRepository;

    private Company company;
    private Job testJob;

    @BeforeEach
    void setUp() {
        jobRepository.deleteAll();
        companyRepository.deleteAll();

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

        testJob = Job.builder()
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
    }

    @Test
    @DisplayName("Should create job successfully")
    void testCreateJob() {
        Job created = jobService.createJob(testJob);

        assertNotNull(created.getId());
        assertEquals("Software Engineer", created.getTitle());
        assertEquals(JobStatus.OPEN, created.getStatus());
    }

    @Test
    @DisplayName("Should retrieve job by ID")
    void testGetJobById() {
        Job created = jobService.createJob(testJob);

        var retrieved = jobService.getJobById(created.getId());

        assertTrue(retrieved.isPresent());
        assertEquals("Software Engineer", retrieved.get().getTitle());
    }

    @Test
    @DisplayName("Should search jobs with filters")
    void testSearchJobs() {
        jobService.createJob(testJob);

        Pageable pageable = PageRequest.of(0, 10);
        Page<Job> results = jobService.searchJobs(
                "Software", "NYC", JobType.FULL_TIME, JobStatus.OPEN, pageable);

        assertEquals(1, results.getTotalElements());
    }

    @Test
    @DisplayName("Should get active jobs")
    void testGetActiveJobs() {
        jobService.createJob(testJob);

        Pageable pageable = PageRequest.of(0, 10);
        Page<Job> results = jobService.getActiveJobs(pageable);

        assertEquals(1, results.getTotalElements());
    }

    @Test
    @DisplayName("Should close job successfully")
    void testCloseJob() {
        Job created = jobService.createJob(testJob);

        Job closed = jobService.closeJob(created.getId());

        assertEquals(JobStatus.CLOSED, closed.getStatus());
    }

    @Test
    @DisplayName("Should delete job successfully")
    void testDeleteJob() {
        Job created = jobService.createJob(testJob);
        Long jobId = created.getId();

        jobService.deleteJob(jobId);

        assertTrue(jobService.getJobById(jobId).isEmpty());
    }
}
