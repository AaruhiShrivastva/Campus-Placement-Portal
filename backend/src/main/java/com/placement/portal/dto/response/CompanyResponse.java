package com.placement.portal.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CompanyResponse {
    private Long id;
    private String name;
    private String description;
    private String website;
    private String email;
    private String industry;
    private Integer jobCount;
    private Integer recruiterCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
