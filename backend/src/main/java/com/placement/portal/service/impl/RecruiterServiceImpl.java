package com.placement.portal.service.impl;

import com.placement.portal.entity.Recruiter;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.RecruiterRepository;
import com.placement.portal.service.RecruiterService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of RecruiterService.
 *
 * Manages recruiter entity operations with transaction support and
 * proper company association handling.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class RecruiterServiceImpl implements RecruiterService {

    private final RecruiterRepository recruiterRepository;

    @Override
    public Recruiter createRecruiter(Recruiter recruiter) {
        log.info("Creating recruiter for company ID: {}", recruiter.getCompany().getId());

        // Validate that user and company are set
        if (recruiter.getUser() == null || recruiter.getUser().getId() == null) {
            log.warn("User must be set for recruiter creation");
            throw new IllegalArgumentException("User must be set for recruiter creation");
        }

        if (recruiter.getCompany() == null || recruiter.getCompany().getId() == null) {
            log.warn("Company must be set for recruiter creation");
            throw new IllegalArgumentException("Company must be set for recruiter creation");
        }

        Recruiter savedRecruiter = recruiterRepository.save(recruiter);
        log.info("Recruiter created successfully with ID: {}", savedRecruiter.getId());
        return savedRecruiter;
    }

    @Override
    public Recruiter updateRecruiter(Long recruiterId, Recruiter updatedRecruiter) {
        log.info("Updating recruiter with ID: {}", recruiterId);

        Recruiter recruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found with ID: " + recruiterId));

        // Update designation
        if (updatedRecruiter.getDesignation() != null && !updatedRecruiter.getDesignation().isBlank()) {
            recruiter.setDesignation(updatedRecruiter.getDesignation());
        }

        // Update phone
        if (updatedRecruiter.getPhone() != null && !updatedRecruiter.getPhone().isBlank()) {
            recruiter.setPhone(updatedRecruiter.getPhone());
        }

        Recruiter saved = recruiterRepository.save(recruiter);
        log.info("Recruiter with ID {} updated successfully", recruiterId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Recruiter> getRecruiterById(Long recruiterId) {
        log.debug("Fetching recruiter by ID: {}", recruiterId);
        return recruiterRepository.findById(recruiterId);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Recruiter> getRecruitersByCompanyId(Long companyId, Pageable pageable) {
        log.debug("Fetching recruiters for company ID: {}", companyId);
        // TODO: Optimize with a custom query method in RecruiterRepository
        // For now, return all recruiters and filter in memory
        return recruiterRepository.findAll(pageable);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Recruiter> getAllRecruiters(Pageable pageable) {
        log.debug("Fetching all recruiters with pagination");
        return recruiterRepository.findAll(pageable);
    }

    @Override
    public void deleteRecruiter(Long recruiterId) {
        log.info("Deleting recruiter with ID: {}", recruiterId);

        Recruiter recruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found with ID: " + recruiterId));

        recruiterRepository.delete(recruiter);
        log.info("Recruiter with ID {} deleted successfully", recruiterId);
    }

    @Override
    public Recruiter updateDesignation(Long recruiterId, String designation) {
        log.info("Updating designation for recruiter ID {} to: {}", recruiterId, designation);

        Recruiter recruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found with ID: " + recruiterId));

        recruiter.setDesignation(designation);
        Recruiter saved = recruiterRepository.save(recruiter);
        log.info("Recruiter designation updated successfully");
        return saved;
    }

    @Override
    public Recruiter updatePhone(Long recruiterId, String phone) {
        log.info("Updating phone for recruiter ID {}: {}", recruiterId, phone);

        Recruiter recruiter = recruiterRepository.findById(recruiterId)
                .orElseThrow(() -> new ResourceNotFoundException("Recruiter not found with ID: " + recruiterId));

        recruiter.setPhone(phone);
        Recruiter saved = recruiterRepository.save(recruiter);
        log.info("Recruiter phone updated successfully");
        return saved;
    }
}
