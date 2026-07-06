package com.placement.portal.mapper;

import com.placement.portal.dto.response.JobResponse;
import com.placement.portal.entity.Job;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface JobMapper {
    @Mapping(source = "company.id", target = "companyId")
    @Mapping(source = "company.name", target = "companyName")
    @Mapping(target = "jobType", expression = "java(job.getJobType() != null ? job.getJobType().name() : null)")
    @Mapping(target = "status", expression = "java(job.getStatus() != null ? job.getStatus().name() : null)")
    @Mapping(target = "applicationCount", expression = "java(job.getApplications() != null ? job.getApplications().size() : 0)")
    JobResponse toResponse(Job job);
}
