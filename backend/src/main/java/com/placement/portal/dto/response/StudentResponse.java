package com.placement.portal.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class StudentResponse {
    private Long id;
    private UserResponse user;
    private String rollNumber;
    private String department;
    private Double cgpa;
    private Integer graduationYear;
    private String phone;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
