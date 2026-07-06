package com.placement.portal.service;

import com.placement.portal.entity.Resume;

import java.util.List;
import java.util.Optional;

/**
 * Service interface for Resume-related business logic.
 *
 * Responsibilities:
 * - Resume CRUD operations
 * - Resume management for students
 * - Default resume handling
 * - Resume file management
 */
public interface ResumeService {

    /**
     * Upload a new resume for a student.
     *
     * @param resume the resume entity to create
     * @return the created resume with ID
     * @throws IllegalArgumentException if student not found or validation fails
     */
    Resume uploadResume(Resume resume);

    /**
     * Update an existing resume.
     *
     * @param resumeId the ID of the resume to update
     * @param resume the updated resume details
     * @return the updated resume
     * @throws IllegalArgumentException if resume not found
     */
    Resume updateResume(Long resumeId, Resume resume);

    /**
     * Get resume by ID.
     *
     * @param resumeId the resume ID
     * @return Optional containing the resume if found
     */
    Optional<Resume> getResumeById(Long resumeId);

    /**
     * Get all resumes for a student.
     *
     * @param studentId the student ID
     * @return list of resumes for the student
     */
    List<Resume> getResumesByStudentId(Long studentId);

    /**
     * Get the default resume for a student.
     *
     * @param studentId the student ID
     * @return Optional containing the default resume if found
     */
    Optional<Resume> getDefaultResumeByStudentId(Long studentId);

    /**
     * Delete resume by ID.
     *
     * @param resumeId the resume ID
     * @throws IllegalArgumentException if resume not found
     */
    void deleteResume(Long resumeId);

    /**
     * Set a resume as default for a student.
     * Automatically unsets any previously default resume.
     *
     * @param resumeId the resume ID
     * @return the updated resume with isDefault set to true
     * @throws IllegalArgumentException if resume not found
     */
    Resume setAsDefault(Long resumeId);

    /**
     * Check if a resume is the default for its student.
     *
     * @param resumeId the resume ID
     * @return true if the resume is default
     */
    boolean isDefault(Long resumeId);

    /**
     * Get count of resumes for a student.
     *
     * @param studentId the student ID
     * @return count of resumes
     */
    long getResumeCount(Long studentId);

    /**
     * Update resume file URL.
     *
     * @param resumeId the resume ID
     * @param fileUrl the new file URL
     * @return the updated resume
     * @throws IllegalArgumentException if resume not found
     */
    Resume updateFileUrl(Long resumeId, String fileUrl);
}
