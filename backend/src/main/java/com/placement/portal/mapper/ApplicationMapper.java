package com.placement.portal.mapper;

import com.placement.portal.dto.response.ApplicationResponse;
import com.placement.portal.entity.Application;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ApplicationMapper {
    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "student.user.name", target = "studentName")
    @Mapping(source = "job.id", target = "jobId")
    @Mapping(source = "job.title", target = "jobTitle")
    @Mapping(source = "resume.id", target = "resumeId")
    @Mapping(source = "resume.title", target = "resumeTitle")
    @Mapping(target = "status", expression = "java(application.getStatus() != null ? application.getStatus().name() : null)")
    @Mapping(target = "interviewCount", expression = "java(application.getInterviews() != null ? application.getInterviews().size() : 0)")
    ApplicationResponse toResponse(Application application);
}
