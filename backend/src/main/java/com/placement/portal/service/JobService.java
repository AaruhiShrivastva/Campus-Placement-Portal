package com.placement.portal.service;

import com.placement.portal.entity.Job;
import com.placement.portal.entity.JobStatus;
import com.placement.portal.entity.JobType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Service interface for Job-related business logic.
 *
 * Responsibilities:
 * - Job CRUD operations
 * - Job search and filtering
 * - Job status management
 * - Job listing management
 */
public interface JobService {

    /**
     * Create a new job posting.
     *
     * @param job the job entity to create
     * @return the created job with ID
     * @throws IllegalArgumentException if company not found or validation fails
     */
    Job createJob(Job job);

    /**
     * Update an existing job.
     *
     * @param jobId the ID of the job to update
     * @param job the updated job details
     * @return the updated job
     * @throws IllegalArgumentException if job not found
     */
    Job updateJob(Long jobId, Job job);

    /**
     * Get job by ID.
     *
     * @param jobId the job ID
     * @return Optional containing the job if found
     */
    Optional<Job> getJobById(Long jobId);

    /**
     * Get all jobs with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of jobs
     */
    Page<Job> getAllJobs(Pageable pageable);

    /**
     * Search jobs with filters.
     *
     * @param search search query (searches title, description, company name)
     * @param location the job location (optional)
     * @param jobType the job type (optional)
     * @param status the job status (optional)
     * @param pageable pagination information
     * @return paginated list of filtered jobs
     */
    Page<Job> searchJobs(String search, String location, JobType jobType, JobStatus status, Pageable pageable);

    /**
     * Get jobs by company ID.
     *
     * @param companyId the company ID
     * @param pageable pagination information
     * @return paginated list of jobs for the company
     */
    Page<Job> getJobsByCompanyId(Long companyId, Pageable pageable);

    /**
     * Delete job by ID.
     *
     * @param jobId the job ID
     * @throws IllegalArgumentException if job not found
     */
    void deleteJob(Long jobId);

    /**
     * Update job status.
     *
     * @param jobId the job ID
     * @param status the new status
     * @return the updated job
     * @throws IllegalArgumentException if job not found
     */
    Job updateJobStatus(Long jobId, JobStatus status);

    /**
     * Get active jobs (status = ACTIVE).
     *
     * @param pageable pagination information
     * @return paginated list of active jobs
     */
    Page<Job> getActiveJobs(Pageable pageable);

    /**
     * Close a job (change status to CLOSED).
     *
     * @param jobId the job ID
     * @return the updated job with CLOSED status
     * @throws IllegalArgumentException if job not found
     */
    Job closeJob(Long jobId);
}
