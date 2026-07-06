package com.placement.portal.mapper;

import com.placement.portal.dto.response.RecruiterResponse;
import com.placement.portal.entity.Recruiter;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface RecruiterMapper {
    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "user", target = "user")
    RecruiterResponse toResponse(Recruiter recruiter);
}
