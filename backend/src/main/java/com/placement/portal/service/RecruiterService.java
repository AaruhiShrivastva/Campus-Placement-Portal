package com.placement.portal.service;

import com.placement.portal.entity.Recruiter;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Service interface for Recruiter-related business logic.
 *
 * Responsibilities:
 * - Recruiter CRUD operations
 * - Recruiter retrieval and search
 * - Recruiter company association
 * - Recruiter profile management
 */
public interface RecruiterService {

    /**
     * Create a new recruiter.
     *
     * @param recruiter the recruiter entity to create
     * @return the created recruiter with ID
     * @throws IllegalArgumentException if user or company not found
     */
    Recruiter createRecruiter(Recruiter recruiter);

    /**
     * Update an existing recruiter.
     *
     * @param recruiterId the ID of the recruiter to update
     * @param recruiter the updated recruiter details
     * @return the updated recruiter
     * @throws IllegalArgumentException if recruiter not found
     */
    Recruiter updateRecruiter(Long recruiterId, Recruiter recruiter);

    /**
     * Get recruiter by ID.
     *
     * @param recruiterId the recruiter ID
     * @return Optional containing the recruiter if found
     */
    Optional<Recruiter> getRecruiterById(Long recruiterId);

    /**
     * Get recruiters by company ID.
     *
     * @param companyId the company ID
     * @param pageable pagination information
     * @return paginated list of recruiters for the company
     */
    Page<Recruiter> getRecruitersByCompanyId(Long companyId, Pageable pageable);

    /**
     * Get all recruiters with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of all recruiters
     */
    Page<Recruiter> getAllRecruiters(Pageable pageable);

    /**
     * Delete recruiter by ID.
     *
     * @param recruiterId the recruiter ID
     * @throws IllegalArgumentException if recruiter not found
     */
    void deleteRecruiter(Long recruiterId);

    /**
     * Update recruiter designation.
     *
     * @param recruiterId the recruiter ID
     * @param designation the new designation
     * @return the updated recruiter
     * @throws IllegalArgumentException if recruiter not found
     */
    Recruiter updateDesignation(Long recruiterId, String designation);

    /**
     * Update recruiter phone.
     *
     * @param recruiterId the recruiter ID
     * @param phone the new phone number
     * @return the updated recruiter
     * @throws IllegalArgumentException if recruiter not found
     */
    Recruiter updatePhone(Long recruiterId, String phone);
}
