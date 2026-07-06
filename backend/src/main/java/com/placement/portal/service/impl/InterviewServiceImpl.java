package com.placement.portal.service.impl;

import com.placement.portal.entity.Interview;
import com.placement.portal.entity.InterviewStatus;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.InterviewRepository;
import com.placement.portal.service.InterviewService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Implementation of InterviewService.
 *
 * Manages interview entity operations with scheduling validation,
 * feedback management, and status tracking.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class InterviewServiceImpl implements InterviewService {

    private final InterviewRepository interviewRepository;

    @Override
    public Interview scheduleInterview(Interview interview) {
        log.info("Scheduling interview for application ID: {}", interview.getApplication().getId());

        // Validate required entities
        if (interview.getApplication() == null || interview.getApplication().getId() == null) {
            log.warn("Application must be set for interview scheduling");
            throw new IllegalArgumentException("Application must be set for interview scheduling");
        }

        if (interview.getRecruiter() == null || interview.getRecruiter().getId() == null) {
            log.warn("Recruiter must be set for interview scheduling");
            throw new IllegalArgumentException("Recruiter must be set for interview scheduling");
        }

        // Validate scheduled time is in the future
        if (interview.getScheduledTime() == null) {
            log.warn("Scheduled time must be set");
            throw new IllegalArgumentException("Scheduled time must be set");
        }

        if (interview.getScheduledTime().isBefore(LocalDateTime.now())) {
            log.warn("Scheduled time must be in the future");
            throw new IllegalArgumentException("Scheduled time must be in the future");
        }

        // Set default status if not provided
        if (interview.getStatus() == null) {
            interview.setStatus(InterviewStatus.SCHEDULED);
        }

        Interview savedInterview = interviewRepository.save(interview);
        log.info("Interview scheduled successfully with ID: {}", savedInterview.getId());
        return savedInterview;
    }

    @Override
    public Interview updateInterview(Long interviewId, Interview updatedInterview) {
        log.info("Updating interview with ID: {}", interviewId);

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with ID: " + interviewId));

        // Update location
        if (updatedInterview.getLocation() != null && !updatedInterview.getLocation().isBlank()) {
            interview.setLocation(updatedInterview.getLocation());
        }

        // Update scheduled time (only if interview hasn't been completed or cancelled)
        if (updatedInterview.getScheduledTime() != null &&
                interview.getStatus() != InterviewStatus.COMPLETED &&
                interview.getStatus() != InterviewStatus.CANCELLED) {
            if (updatedInterview.getScheduledTime().isBefore(LocalDateTime.now())) {
                log.warn("Scheduled time must be in the future");
                throw new IllegalArgumentException("Scheduled time must be in the future");
            }
            interview.setScheduledTime(updatedInterview.getScheduledTime());
        }

        Interview saved = interviewRepository.save(interview);
        log.info("Interview with ID {} updated successfully", interviewId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Interview> getInterviewById(Long interviewId) {
        log.debug("Fetching interview by ID: {}", interviewId);
        return interviewRepository.findById(interviewId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Interview> getInterviewsByStudentId(Long studentId, Pageable pageable) {
        log.debug("Fetching interviews for student ID: {}", studentId);
        return interviewRepository.findByApplicationStudentId(studentId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Interview> getInterviewsByRecruiterId(Long recruiterId, Pageable pageable) {
        log.debug("Fetching interviews for recruiter ID: {}", recruiterId);
        return interviewRepository.findByRecruiterId(recruiterId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Interview> getInterviewsByCompanyId(Long companyId, Pageable pageable) {
        log.debug("Fetching interviews for company ID: {}", companyId);
        return interviewRepository.findByApplicationJobCompanyId(companyId, pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Interview> getAllInterviews(Pageable pageable) {
        log.debug("Fetching all interviews with pagination");
        return interviewRepository.findAll(pageable);
    }

    @Override
    public void deleteInterview(Long interviewId) {
        log.info("Deleting interview with ID: {}", interviewId);

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with ID: " + interviewId));

        interviewRepository.delete(interview);
        log.info("Interview with ID {} deleted successfully", interviewId);
    }

    @Override
    public Interview updateInterviewStatus(Long interviewId, InterviewStatus status) {
        log.info("Updating interview status for ID {} to: {}", interviewId, status);

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with ID: " + interviewId));

        interview.setStatus(status);
        Interview saved = interviewRepository.save(interview);
        log.info("Interview status updated successfully");
        return saved;
    }

    @Override
    public Interview addFeedback(Long interviewId, String feedback, Integer rating) {
        log.info("Adding feedback to interview ID: {} with rating: {}", interviewId, rating);

        // Validate rating
        if (rating == null || rating < 1 || rating > 5) {
            log.warn("Rating must be between 1 and 5");
            throw new IllegalArgumentException("Rating must be between 1 and 5");
        }

        Interview interview = interviewRepository.findById(interviewId)
                .orElseThrow(() -> new ResourceNotFoundException("Interview not found with ID: " + interviewId));

        interview.setFeedback(feedback);
        interview.setRating(rating);

        // Mark as completed if not already
        if (interview.getStatus() != InterviewStatus.COMPLETED) {
            interview.setStatus(InterviewStatus.COMPLETED);
        }

        Interview saved = interviewRepository.save(interview);
        log.info("Feedback added successfully to interview");
        return saved;
    }

    @Override
    public Interview completeInterview(Long interviewId) {
        log.info("Completing interview with ID: {}", interviewId);
        return updateInterviewStatus(interviewId, InterviewStatus.COMPLETED);
    }

    @Override
    public Interview cancelInterview(Long interviewId) {
        log.info("Cancelling interview with ID: {}", interviewId);
        return updateInterviewStatus(interviewId, InterviewStatus.CANCELLED);
    }
}
