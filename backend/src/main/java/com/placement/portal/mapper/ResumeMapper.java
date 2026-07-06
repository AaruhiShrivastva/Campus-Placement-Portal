package com.placement.portal.mapper;

import com.placement.portal.dto.response.ResumeResponse;
import com.placement.portal.entity.Resume;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ResumeMapper {
    @Mapping(source = "student.id", target = "studentId")
    @Mapping(source = "default", target = "isDefault")
    ResumeResponse toResponse(Resume resume);
}
