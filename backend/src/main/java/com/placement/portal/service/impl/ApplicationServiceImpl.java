package com.placement.portal.service.impl;

import com.placement.portal.entity.Application;
import com.placement.portal.entity.ApplicationStatus;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.ApplicationRepository;
import com.placement.portal.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of ApplicationService.
 *
 * Manages application entity operations with validation for duplicate
 * applications and proper status management.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    @Override
    public Application createApplication(Application application) {
        log.info("Creating application for student ID: {} to job ID: {}",
                application.getStudent().getId(), application.getJob().getId());

        // Validate required entities
        if (application.getStudent() == null || application.getStudent().getId() == null) {
            log.warn("Student must be set for application creation");
            throw new IllegalArgumentException("Student must be set for application creation");
        }

        if (application.getJob() == null || application.getJob().getId() == null) {
            log.warn("Job must be set for application creation");
            throw new IllegalArgumentException("Job must be set for application creation");
        }

        if (application.getResume() == null || application.getResume().getId() == null) {
            log.warn("Resume must be set for application creation");
            throw new IllegalArgumentException("Resume must be set for application creation");
        }

        // Check if student has already applied to this job
        if (applicationRepository.existsByStudentIdAndJobId(
                application.getStudent().getId(),
                application.getJob().getId())) {
            log.warn("Student {} has already applied to job {}", 
                    application.getStudent().getId(), application.getJob().getId());
            throw new IllegalArgumentException("Student has already applied to this job");
        }

        // Set default status if not provided
        if (application.getStatus() == null) {
            application.setStatus(ApplicationStatus.APPLIED);
        }

        Application savedApplication = applicationRepository.save(application);
        log.info("Application created successfully with ID: {}", savedApplication.getId());
        return savedApplication;
    }

    @Override
    public Application updateApplication(Long applicationId, Application updatedApplication) {
        log.info("Updating application with ID: {}", applicationId);

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with ID: " + applicationId));

        // Update cover letter
        if (updatedApplication.getCoverLetter() != null && !updatedApplication.getCoverLetter().isBlank()) {
            application.setCoverLetter(updatedApplication.getCoverLetter());
        }

        // Status can be updated via dedicated method
        if (updatedApplication.getStatus() != null) {
            application.setStatus(updatedApplication.getStatus());
        }

        Application saved = applicationRepository.save(application);
        log.info("Application with ID {} updated successfully", applicationId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Application> getApplicationById(Long applicationId) {
        log.debug("Fetching application by ID: {}", applicationId);
        return applicationRepository.findById(applicationId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Application> getApplicationsByStudentId(Long studentId, Pageable pageable) {
        log.debug("Fetching applications for student ID: {}", studentId);
        return applicationRepository.findByStudentId(studentId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Application> getApplicationsByJobId(Long jobId, Pageable pageable) {
        log.debug("Fetching applications for job ID: {}", jobId);
        return applicationRepository.findByJobId(jobId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Application> getApplicationsByCompanyId(Long companyId, Pageable pageable) {
        log.debug("Fetching applications for company ID: {}", companyId);
        return applicationRepository.findByJobCompanyId(companyId, pageable);
    }

    @Override
    public void deleteApplication(Long applicationId) {
        log.info("Deleting application with ID: {}", applicationId);

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with ID: " + applicationId));

        applicationRepository.delete(application);
        log.info("Application with ID {} deleted successfully", applicationId);
    }

    @Override
    public Application updateApplicationStatus(Long applicationId, ApplicationStatus status) {
        log.info("Updating application status for ID {} to: {}", applicationId, status);

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with ID: " + applicationId));

        application.setStatus(status);
        Application saved = applicationRepository.save(application);
        log.info("Application status updated successfully");
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean hasStudentApplied(Long studentId, Long jobId) {
        log.debug("Checking if student {} has applied to job {}", studentId, jobId);
        return applicationRepository.existsByStudentIdAndJobId(studentId, jobId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Application> getAllApplications(Pageable pageable) {
        log.debug("Fetching all applications with pagination");
        return applicationRepository.findAll(pageable);
    }

    @Override
    public Application updateCoverLetter(Long applicationId, String coverLetter) {
        log.info("Updating cover letter for application ID: {}", applicationId);

        Application application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found with ID: " + applicationId));

        application.setCoverLetter(coverLetter);
        Application saved = applicationRepository.save(application);
        log.info("Cover letter updated successfully");
        return saved;
    }
}
