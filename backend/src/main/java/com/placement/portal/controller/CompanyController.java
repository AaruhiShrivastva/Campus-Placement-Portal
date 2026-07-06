package com.placement.portal.controller;

import com.placement.portal.dto.response.ApiResponse;
import com.placement.portal.dto.response.CompanyResponse;
import com.placement.portal.dto.request.CompanyRequest;
import com.placement.portal.entity.Company;
import com.placement.portal.mapper.CompanyMapper;
import com.placement.portal.service.CompanyService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Company Controller.
 * Handles company-related REST endpoints.
 */
@RestController
@RequestMapping("/api/companies")
@RequiredArgsConstructor
@Slf4j
@Tag(name = "Companies", description = "Company management endpoints")
public class CompanyController {

    private final CompanyService companyService;
    private final CompanyMapper companyMapper;

    @PostMapping
    @Operation(summary = "Create new company")
    public ResponseEntity<ApiResponse<CompanyResponse>> createCompany(
            @Valid @RequestBody CompanyRequest request) {
        log.info("Creating company: {}", request.getName());
        Company company = Company.builder()
                .name(request.getName())
                .description(request.getDescription())
                .website(request.getWebsite())
                .email(request.getEmail())
                .industry(request.getIndustry())
                .build();
        Company created = companyService.createCompany(company);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.<CompanyResponse>builder()
                        .success(true)
                        .message("Company created successfully")
                        .data(companyMapper.toResponse(created))
                        .build());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get company by ID")
    public ResponseEntity<ApiResponse<CompanyResponse>> getCompanyById(@PathVariable Long id) {
        log.info("Fetching company with ID: {}", id);
        return companyService.getCompanyById(id)
                .map(company -> ResponseEntity.ok(ApiResponse.<CompanyResponse>builder()
                        .success(true)
                        .message("Company retrieved successfully")
                        .data(companyMapper.toResponse(company))
                        .build()))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping
    @Operation(summary = "Get all companies with pagination")
    public ResponseEntity<ApiResponse<Page<CompanyResponse>>> getAllCompanies(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        log.info("Fetching all companies");
        Pageable pageable = PageRequest.of(page, size);
        Page<CompanyResponse> companies = companyService.getAllCompanies(pageable)
                .map(companyMapper::toResponse);
        return ResponseEntity.ok(ApiResponse.<Page<CompanyResponse>>builder()
                .success(true)
                .message("Companies retrieved successfully")
                .data(companies)
                .build());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update company")
    public ResponseEntity<ApiResponse<CompanyResponse>> updateCompany(
            @PathVariable Long id,
            @Valid @RequestBody CompanyRequest request) {
        log.info("Updating company with ID: {}", id);
        Company company = Company.builder()
                .description(request.getDescription())
                .website(request.getWebsite())
                .email(request.getEmail())
                .industry(request.getIndustry())
                .build();
        Company updated = companyService.updateCompany(id, company);
        return ResponseEntity.ok(ApiResponse.<CompanyResponse>builder()
                .success(true)
                .message("Company updated successfully")
                .data(companyMapper.toResponse(updated))
                .build());
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete company")
    public ResponseEntity<ApiResponse<Void>> deleteCompany(@PathVariable Long id) {
        log.info("Deleting company with ID: {}", id);
        companyService.deleteCompany(id);
        return ResponseEntity.ok(ApiResponse.<Void>builder()
                .success(true)
                .message("Company deleted successfully")
                .build());
    }
}
