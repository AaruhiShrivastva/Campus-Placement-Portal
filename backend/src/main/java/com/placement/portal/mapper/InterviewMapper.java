package com.placement.portal.mapper;

import com.placement.portal.dto.response.InterviewResponse;
import com.placement.portal.entity.Interview;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface InterviewMapper {
    @Mapping(source = "application.id", target = "applicationId")
    @Mapping(source = "recruiter.id", target = "recruiterId")
    @Mapping(source = "recruiter.user.name", target = "recruiterName")
    @Mapping(target = "status", expression = "java(interview.getStatus() != null ? interview.getStatus().name() : null)")
    InterviewResponse toResponse(Interview interview);
}
