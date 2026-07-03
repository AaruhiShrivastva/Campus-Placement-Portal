package com.placement.portal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class JobRequest {

    @NotBlank(message = "Job title is required")
    private String title;

    @NotBlank(message = "Job description is required")
    private String description;

    private String requirements;

    private String location;

    private String salaryRange;

    @NotBlank(message = "Job type is required (e.g. FULL_TIME, INTERNSHIP)")
    private String jobType;
}
