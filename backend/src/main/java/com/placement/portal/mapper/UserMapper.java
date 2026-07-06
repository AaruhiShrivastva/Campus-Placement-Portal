package com.placement.portal.mapper;

import com.placement.portal.dto.response.UserResponse;
import com.placement.portal.entity.User;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UserMapper {
    UserResponse toResponse(User user);
    User toEntity(UserResponse userResponse);
}
