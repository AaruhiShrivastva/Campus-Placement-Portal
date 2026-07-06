package com.placement.portal.mapper;

import com.placement.portal.dto.response.CompanyResponse;
import com.placement.portal.entity.Company;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface CompanyMapper {
    @Mapping(target = "jobCount", expression = "java(company.getJobs() != null ? company.getJobs().size() : 0)")
    @Mapping(target = "recruiterCount", expression = "java(company.getRecruiters() != null ? company.getRecruiters().size() : 0)")
    CompanyResponse toResponse(Company company);
}
