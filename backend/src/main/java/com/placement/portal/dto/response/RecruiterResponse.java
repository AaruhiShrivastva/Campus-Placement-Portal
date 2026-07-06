package com.placement.portal.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecruiterResponse {
    private Long id;
    private UserResponse user;
    private Long companyId;
    private String designation;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
