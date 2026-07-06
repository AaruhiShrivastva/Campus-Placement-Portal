package com.placement.portal.service.impl;

import com.placement.portal.entity.Resume;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.ResumeRepository;
import com.placement.portal.service.ResumeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Implementation of ResumeService.
 *
 * Manages resume entity operations with support for multiple resumes
 * per student and default resume handling.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;

    @Override
    public Resume uploadResume(Resume resume) {
        log.info("Uploading resume for student ID: {}", resume.getStudent().getId());

        // Validate required fields
        if (resume.getStudent() == null || resume.getStudent().getId() == null) {
            log.warn("Student must be set for resume upload");
            throw new IllegalArgumentException("Student must be set for resume upload");
        }

        if (resume.getTitle() == null || resume.getTitle().isBlank()) {
            log.warn("Resume title is required");
            throw new IllegalArgumentException("Resume title is required");
        }

        if (resume.getFileUrl() == null || resume.getFileUrl().isBlank()) {
            log.warn("File URL is required");
            throw new IllegalArgumentException("File URL is required");
        }

        // If this is the first resume or marked as default, set it as default
        List<Resume> existingResumes = resumeRepository.findByStudentId(resume.getStudent().getId());
        if (existingResumes.isEmpty() || resume.isDefault()) {
            // If marking as default, unset other defaults first
            if (resume.isDefault()) {
                existingResumes.forEach(r -> {
                    r.setDefault(false);
                    resumeRepository.save(r);
                });
            }
            resume.setDefault(true);
        }

        Resume savedResume = resumeRepository.save(resume);
        log.info("Resume uploaded successfully with ID: {}", savedResume.getId());
        return savedResume;
    }

    @Override
    public Resume updateResume(Long resumeId, Resume updatedResume) {
        log.info("Updating resume with ID: {}", resumeId);

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found with ID: " + resumeId));

        // Update title
        if (updatedResume.getTitle() != null && !updatedResume.getTitle().isBlank()) {
            resume.setTitle(updatedResume.getTitle());
        }

        // Update file URL
        if (updatedResume.getFileUrl() != null && !updatedResume.getFileUrl().isBlank()) {
            resume.setFileUrl(updatedResume.getFileUrl());
        }

        Resume saved = resumeRepository.save(resume);
        log.info("Resume with ID {} updated successfully", resumeId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Resume> getResumeById(Long resumeId) {
        log.debug("Fetching resume by ID: {}", resumeId);
        return resumeRepository.findById(resumeId);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Resume> getResumesByStudentId(Long studentId) {
        log.debug("Fetching all resumes for student ID: {}", studentId);
        return resumeRepository.findByStudentId(studentId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Resume> getDefaultResumeByStudentId(Long studentId) {
        log.debug("Fetching default resume for student ID: {}", studentId);
        return resumeRepository.findByStudentIdAndIsDefaultTrue(studentId);
    }

    @Override
    public void deleteResume(Long resumeId) {
        log.info("Deleting resume with ID: {}", resumeId);

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found with ID: " + resumeId));

        resumeRepository.delete(resume);
        log.info("Resume with ID {} deleted successfully", resumeId);
    }

    @Override
    public Resume setAsDefault(Long resumeId) {
        log.info("Setting resume ID {} as default", resumeId);

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found with ID: " + resumeId));

        // Get all resumes for this student
        List<Resume> studentResumes = resumeRepository.findByStudentId(resume.getStudent().getId());

        // Unset other defaults
        studentResumes.forEach(r -> {
            if (!r.getId().equals(resumeId) && r.isDefault()) {
                r.setDefault(false);
                resumeRepository.save(r);
            }
        });

        // Set this as default
        resume.setDefault(true);
        Resume saved = resumeRepository.save(resume);
        log.info("Resume set as default successfully");
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public boolean isDefault(Long resumeId) {
        log.debug("Checking if resume ID {} is default", resumeId);
        Optional<Resume> resume = resumeRepository.findById(resumeId);
        return resume.isPresent() && resume.get().isDefault();
    }

    @Override
    @Transactional(readOnly = true)
    public long getResumeCount(Long studentId) {
        log.debug("Getting resume count for student ID: {}", studentId);
        return resumeRepository.findByStudentId(studentId).size();
    }

    @Override
    public Resume updateFileUrl(Long resumeId, String fileUrl) {
        log.info("Updating file URL for resume ID: {}", resumeId);

        if (fileUrl == null || fileUrl.isBlank()) {
            log.warn("File URL cannot be empty");
            throw new IllegalArgumentException("File URL cannot be empty");
        }

        Resume resume = resumeRepository.findById(resumeId)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found with ID: " + resumeId));

        resume.setFileUrl(fileUrl);
        Resume saved = resumeRepository.save(resume);
        log.info("Resume file URL updated successfully");
        return saved;
    }
}
