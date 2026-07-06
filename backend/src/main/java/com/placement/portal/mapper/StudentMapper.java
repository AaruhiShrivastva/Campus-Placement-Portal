package com.placement.portal.mapper;

import com.placement.portal.dto.response.StudentResponse;
import com.placement.portal.entity.Student;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring", uses = UserMapper.class)
public interface StudentMapper {
    @Mapping(source = "user", target = "user")
    StudentResponse toResponse(Student student);
}
