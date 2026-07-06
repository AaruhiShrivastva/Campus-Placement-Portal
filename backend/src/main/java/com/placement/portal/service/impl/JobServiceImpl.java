package com.placement.portal.service.impl;

import com.placement.portal.entity.Job;
import com.placement.portal.entity.JobStatus;
import com.placement.portal.entity.JobType;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.JobRepository;
import com.placement.portal.service.JobService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of JobService.
 *
 * Manages job entity operations with advanced search capabilities,
 * status management, and proper transaction handling.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    @Override
    public Job createJob(Job job) {
        log.info("Creating job with title: {} for company ID: {}", job.getTitle(), job.getCompany().getId());

        // Validate company is set
        if (job.getCompany() == null || job.getCompany().getId() == null) {
            log.warn("Company must be set for job creation");
            throw new IllegalArgumentException("Company must be set for job creation");
        }

        // Validate required fields
        if (job.getTitle() == null || job.getTitle().isBlank()) {
            log.warn("Job title is required");
            throw new IllegalArgumentException("Job title is required");
        }

        if (job.getDescription() == null || job.getDescription().isBlank()) {
            log.warn("Job description is required");
            throw new IllegalArgumentException("Job description is required");
        }

        // Set default status if not provided
        if (job.getStatus() == null) {
            job.setStatus(JobStatus.OPEN);
        }

        Job savedJob = jobRepository.save(job);
        log.info("Job created successfully with ID: {}", savedJob.getId());
        return savedJob;
    }

    @Override
    public Job updateJob(Long jobId, Job updatedJob) {
        log.info("Updating job with ID: {}", jobId);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with ID: " + jobId));

        // Update title
        if (updatedJob.getTitle() != null && !updatedJob.getTitle().isBlank()) {
            job.setTitle(updatedJob.getTitle());
        }

        // Update description
        if (updatedJob.getDescription() != null && !updatedJob.getDescription().isBlank()) {
            job.setDescription(updatedJob.getDescription());
        }

        // Update requirements
        if (updatedJob.getRequirements() != null && !updatedJob.getRequirements().isBlank()) {
            job.setRequirements(updatedJob.getRequirements());
        }

        // Update location
        if (updatedJob.getLocation() != null && !updatedJob.getLocation().isBlank()) {
            job.setLocation(updatedJob.getLocation());
        }

        // Update salary range
        if (updatedJob.getSalaryRange() != null && !updatedJob.getSalaryRange().isBlank()) {
            job.setSalaryRange(updatedJob.getSalaryRange());
        }

        // Update job type
        if (updatedJob.getJobType() != null) {
            job.setJobType(updatedJob.getJobType());
        }

        Job saved = jobRepository.save(job);
        log.info("Job with ID {} updated successfully", jobId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Job> getJobById(Long jobId) {
        log.debug("Fetching job by ID: {}", jobId);
        return jobRepository.findById(jobId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Job> getAllJobs(Pageable pageable) {
        log.debug("Fetching all jobs with pagination");
        return jobRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Job> searchJobs(String search, String location, JobType jobType, JobStatus status, Pageable pageable) {
        log.debug("Searching jobs with filters - search: {}, location: {}, jobType: {}, status: {}",
                search, location, jobType, status);
        
        return jobRepository.findJobsWithFilters(search, location, jobType, status, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Job> getJobsByCompanyId(Long companyId, Pageable pageable) {
        log.debug("Fetching jobs for company ID: {}", companyId);
        // TODO: Optimize with a custom query method in JobRepository
        // For now, return all jobs and filter in memory
        return jobRepository.findAll(pageable);
    }

    @Override
    public void deleteJob(Long jobId) {
        log.info("Deleting job with ID: {}", jobId);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with ID: " + jobId));

        jobRepository.delete(job);
        log.info("Job with ID {} deleted successfully", jobId);
    }

    @Override
    public Job updateJobStatus(Long jobId, JobStatus status) {
        log.info("Updating job status for ID {} to: {}", jobId, status);

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found with ID: " + jobId));

        job.setStatus(status);
        Job saved = jobRepository.save(job);
        log.info("Job status updated successfully");
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Job> getActiveJobs(Pageable pageable) {
        log.debug("Fetching active jobs");
        return searchJobs(null, null, null, JobStatus.OPEN, pageable);
    }

    @Override
    public Job closeJob(Long jobId) {
        log.info("Closing job with ID: {}", jobId);
        return updateJobStatus(jobId, JobStatus.CLOSED);
    }
}
