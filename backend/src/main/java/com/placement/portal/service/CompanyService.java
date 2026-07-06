package com.placement.portal.service;

import com.placement.portal.entity.Company;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.Optional;

/**
 * Service interface for Company-related business logic.
 *
 * Responsibilities:
 * - Company CRUD operations
 * - Company retrieval and search
 * - Company profile management
 * - Company recruitment information
 */
public interface CompanyService {

    /**
     * Create a new company.
     *
     * @param company the company entity to create
     * @return the created company with ID
     * @throws IllegalArgumentException if company name already exists
     */
    Company createCompany(Company company);

    /**
     * Update an existing company.
     *
     * @param companyId the ID of the company to update
     * @param company the updated company details
     * @return the updated company
     * @throws IllegalArgumentException if company not found
     */
    Company updateCompany(Long companyId, Company company);

    /**
     * Get company by ID.
     *
     * @param companyId the company ID
     * @return Optional containing the company if found
     */
    Optional<Company> getCompanyById(Long companyId);

    /**
     * Get company by name.
     *
     * @param name the company name
     * @return Optional containing the company if found
     */
    Optional<Company> getCompanyByName(String name);

    /**
     * Get all companies with pagination.
     *
     * @param pageable pagination information
     * @return paginated list of companies
     */
    Page<Company> getAllCompanies(Pageable pageable);

    /**
     * Delete company by ID.
     *
     * @param companyId the company ID
     * @throws IllegalArgumentException if company not found
     */
    void deleteCompany(Long companyId);

    /**
     * Check if company exists by name.
     *
     * @param name the company name to check
     * @return true if company with name exists
     */
    boolean existsByName(String name);

    /**
     * Get count of active job postings by company.
     *
     * @param companyId the company ID
     * @return count of active jobs
     */
    long getActiveJobCount(Long companyId);

    /**
     * Get count of recruiters in company.
     *
     * @param companyId the company ID
     * @return count of recruiters
     */
    long getRecruiterCount(Long companyId);
}
