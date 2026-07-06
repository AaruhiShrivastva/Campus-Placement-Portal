package com.placement.portal;

import com.placement.portal.entity.*;
import com.placement.portal.repository.*;
import com.placement.portal.service.CompanyService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Integration Tests for Company Service.
 * Tests company creation, retrieval, and updates.
 */
@SpringBootTest
@ActiveProfiles("test")
@Transactional
@DisplayName("CompanyService Integration Tests")
class CompanyServiceIntegrationTest {

    @Autowired
    private CompanyService companyService;

    @Autowired
    private CompanyRepository companyRepository;

    private Company testCompany;

    @BeforeEach
    void setUp() {
        companyRepository.deleteAll();

        testCompany = Company.builder()
                .name("Tech Corp")
                .description("A leading tech company")
                .website("https://techcorp.com")
                .email("hr@techcorp.com")
                .industry("Information Technology")
                .jobs(new ArrayList<>())
                .recruiters(new ArrayList<>())
                .build();
    }

    @Test
    @DisplayName("Should create a new company successfully")
    void testCreateCompany() {
        Company created = companyService.createCompany(testCompany);

        assertNotNull(created.getId());
        assertEquals("Tech Corp", created.getName());
        assertEquals("Information Technology", created.getIndustry());
    }

    @Test
    @DisplayName("Should throw exception when company name already exists")
    void testCreateCompanyWithDuplicateName() {
        companyService.createCompany(testCompany);

        Company duplicate = Company.builder()
                .name("Tech Corp")
                .description("Another tech company")
                .website("https://another.com")
                .industry("Software")
                .build();

        assertThrows(IllegalArgumentException.class, () -> companyService.createCompany(duplicate));
    }

    @Test
    @DisplayName("Should retrieve company by ID")
    void testGetCompanyById() {
        Company created = companyService.createCompany(testCompany);

        var retrieved = companyService.getCompanyById(created.getId());

        assertTrue(retrieved.isPresent());
        assertEquals("Tech Corp", retrieved.get().getName());
    }

    @Test
    @DisplayName("Should retrieve company by name")
    void testGetCompanyByName() {
        companyService.createCompany(testCompany);

        var retrieved = companyService.getCompanyByName("Tech Corp");

        assertTrue(retrieved.isPresent());
        assertEquals("Tech Corp", retrieved.get().getName());
    }

    @Test
    @DisplayName("Should delete company successfully")
    void testDeleteCompany() {
        Company created = companyService.createCompany(testCompany);
        Long companyId = created.getId();

        companyService.deleteCompany(companyId);

        assertTrue(companyService.getCompanyById(companyId).isEmpty());
    }
}
