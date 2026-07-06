package com.placement.portal.service.impl;

import com.placement.portal.entity.Company;
import com.placement.portal.entity.JobStatus;
import com.placement.portal.exception.ResourceNotFoundException;
import com.placement.portal.repository.CompanyRepository;
import com.placement.portal.service.CompanyService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

/**
 * Implementation of CompanyService.
 *
 * Manages company entity operations with transaction support and
 * comprehensive company profile management.
 */
@Service
@RequiredArgsConstructor
@Transactional
@Slf4j
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public Company createCompany(Company company) {
        log.info("Creating company with name: {}", company.getName());

        // Validate company name is unique
        if (companyRepository.existsByName(company.getName())) {
            log.warn("Company with name {} already exists", company.getName());
            throw new IllegalArgumentException("Company with name " + company.getName() + " already exists");
        }

        Company savedCompany = companyRepository.save(company);
        log.info("Company created successfully with ID: {}", savedCompany.getId());
        return savedCompany;
    }

    @Override
    public Company updateCompany(Long companyId, Company updatedCompany) {
        log.info("Updating company with ID: {}", companyId);

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with ID: " + companyId));

        // Update description
        if (updatedCompany.getDescription() != null && !updatedCompany.getDescription().isBlank()) {
            company.setDescription(updatedCompany.getDescription());
        }

        // Update website
        if (updatedCompany.getWebsite() != null && !updatedCompany.getWebsite().isBlank()) {
            company.setWebsite(updatedCompany.getWebsite());
        }

        // Update email
        if (updatedCompany.getEmail() != null && !updatedCompany.getEmail().isBlank()) {
            company.setEmail(updatedCompany.getEmail());
        }

        // Update industry
        if (updatedCompany.getIndustry() != null && !updatedCompany.getIndustry().isBlank()) {
            company.setIndustry(updatedCompany.getIndustry());
        }

        Company saved = companyRepository.save(company);
        log.info("Company with ID {} updated successfully", companyId);
        return saved;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Company> getCompanyById(Long companyId) {
        log.debug("Fetching company by ID: {}", companyId);
        return companyRepository.findById(companyId);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<Company> getCompanyByName(String name) {
        log.debug("Fetching company by name: {}", name);
        return companyRepository.findByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<Company> getAllCompanies(Pageable pageable) {
        log.debug("Fetching all companies with pagination");
        return companyRepository.findAll(pageable);
    }

    @Override
    public void deleteCompany(Long companyId) {
        log.info("Deleting company with ID: {}", companyId);

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with ID: " + companyId));

        companyRepository.delete(company);
        log.info("Company with ID {} deleted successfully", companyId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByName(String name) {
        log.debug("Checking if company exists with name: {}", name);
        return companyRepository.existsByName(name);
    }

    @Override
    @Transactional(readOnly = true)
    public long getActiveJobCount(Long companyId) {
        log.debug("Getting active job count for company ID: {}", companyId);

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with ID: " + companyId));

        return company.getJobs().stream()
                .filter(job -> job.getStatus() == JobStatus.OPEN)
                .count();
    }

    @Override
    @Transactional(readOnly = true)
    public long getRecruiterCount(Long companyId) {
        log.debug("Getting recruiter count for company ID: {}", companyId);

        Company company = companyRepository.findById(companyId)
                .orElseThrow(() -> new ResourceNotFoundException("Company not found with ID: " + companyId));

        return company.getRecruiters().size();
    }
}
