package com.placement.portal.service;

import com.placement.portal.entity.Application;
import com.placement.portal.entity.ApplicationStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Service interface for Application-related business logic.
 *
 * Responsibilities:
 * - Application CRUD operations
 * - Application status management
 * - Application filtering and search
 * - Application eligibility validation
 */
public interface ApplicationService {

    /**
     * Create a new application.
     * Validates that student hasn't already applied to the same job.
     *
     * @param application the application entity to create
     * @return the created application with ID
     * @throws IllegalArgumentException if validation fails or duplicate application exists
     */
    Application createApplication(Application application);

    /**
     * Update an existing application.
     *
     * @param applicationId the ID of the application to update
     * @param application the updated application details
     * @return the updated application
     * @throws IllegalArgumentException if application not found
     */
    Application updateApplication(Long applicationId, Application application);

    /**
     * Get application by ID.
     *
     * @param applicationId the application ID
     * @return Optional containing the application if found
     */
    Optional<Application> getApplicationById(Long applicationId);

    /**
     * Get applications by student ID.
     *
     * @param studentId the student ID
     * @param pageable pagination information
     * @return paginated list of applications by the student
     */
    Page<Application> getApplicationsByStudentId(Long studentId, Pageable pageable);

    /**
     * Get applications by job ID.
     *
     * @param jobId the job ID
     * @param pageable pagination information
     * @return paginated list of applications for the job
     */
    Page<Application> getApplicationsByJobId(Long jobId, Pageable pageable);

    /**
     * Get applications by company ID.
     *
     * @param companyId the company ID
     * @param pageable pagination information
     * @return paginated list of applications for jobs by the company
     */
    Page<Application> getApplicationsByCompanyId(Long companyId, Pageable pageable);

    /**
     * Delete application by ID.
     *
     * @param applicationId the application ID
     * @throws IllegalArgumentException if application not found
     */
    void deleteApplication(Long applicationId);

    /**
     * Update application status.
     *
     * @param applicationId the application ID
     * @param status the new status
     * @return the updated application
     * @throws IllegalArgumentException if application not found
     */
    Application updateApplicationStatus(Long applicationId, ApplicationStatus status);

    /**
     * Check if a student has already applied to a job.
     *
     * @param studentId the student ID
     * @param jobId the job ID
     * @return true if application exists
     */
    boolean hasStudentApplied(Long studentId, Long jobId);

    /**
     * Get all applications with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of all applications
     */
    Page<Application> getAllApplications(Pageable pageable);

    /**
     * Update cover letter for an application.
     *
     * @param applicationId the application ID
     * @param coverLetter the new cover letter
     * @return the updated application
     * @throws IllegalArgumentException if application not found
     */
    Application updateCoverLetter(Long applicationId, String coverLetter);
}
