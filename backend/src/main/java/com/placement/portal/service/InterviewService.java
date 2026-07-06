package com.placement.portal.service;

import com.placement.portal.entity.Interview;
import com.placement.portal.entity.InterviewStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.time.LocalDateTime;
import java.util.Optional;

/**
 * Service interface for Interview-related business logic.
 *
 * Responsibilities:
 * - Interview CRUD operations
 * - Interview scheduling and management
 * - Interview status tracking
 * - Interview feedback and rating management
 */
public interface InterviewService {

    /**
     * Schedule a new interview.
     *
     * @param interview the interview entity to create
     * @return the created interview with ID
     * @throws IllegalArgumentException if validation fails
     */
    Interview scheduleInterview(Interview interview);

    /**
     * Update an existing interview.
     *
     * @param interviewId the ID of the interview to update
     * @param interview the updated interview details
     * @return the updated interview
     * @throws IllegalArgumentException if interview not found
     */
    Interview updateInterview(Long interviewId, Interview interview);

    /**
     * Get interview by ID.
     *
     * @param interviewId the interview ID
     * @return Optional containing the interview if found
     */
    Optional<Interview> getInterviewById(Long interviewId);

    /**
     * Get interviews for a student.
     *
     * @param studentId the student ID
     * @param pageable pagination information
     * @return paginated list of interviews for the student
     */
    Page<Interview> getInterviewsByStudentId(Long studentId, Pageable pageable);

    /**
     * Get interviews scheduled by a recruiter.
     *
     * @param recruiterId the recruiter ID
     * @param pageable pagination information
     * @return paginated list of interviews scheduled by the recruiter
     */
    Page<Interview> getInterviewsByRecruiterId(Long recruiterId, Pageable pageable);

    /**
     * Get interviews for a company.
     *
     * @param companyId the company ID
     * @param pageable pagination information
     * @return paginated list of interviews for the company
     */
    Page<Interview> getInterviewsByCompanyId(Long companyId, Pageable pageable);

    /**
     * Get all interviews with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of all interviews
     */
    Page<Interview> getAllInterviews(Pageable pageable);

    /**
     * Delete interview by ID.
     *
     * @param interviewId the interview ID
     * @throws IllegalArgumentException if interview not found
     */
    void deleteInterview(Long interviewId);

    /**
     * Update interview status.
     *
     * @param interviewId the interview ID
     * @param status the new status
     * @return the updated interview
     * @throws IllegalArgumentException if interview not found
     */
    Interview updateInterviewStatus(Long interviewId, InterviewStatus status);

    /**
     * Add feedback to an interview.
     *
     * @param interviewId the interview ID
     * @param feedback the feedback text
     * @param rating the rating (1-5)
     * @return the updated interview
     * @throws IllegalArgumentException if interview not found or rating invalid
     */
    Interview addFeedback(Long interviewId, String feedback, Integer rating);

    /**
     * Mark interview as completed.
     *
     * @param interviewId the interview ID
     * @return the updated interview with COMPLETED status
     * @throws IllegalArgumentException if interview not found
     */
    Interview completeInterview(Long interviewId);

    /**
     * Cancel an interview.
     *
     * @param interviewId the interview ID
     * @return the updated interview with CANCELLED status
     * @throws IllegalArgumentException if interview not found
     */
    Interview cancelInterview(Long interviewId);
}
