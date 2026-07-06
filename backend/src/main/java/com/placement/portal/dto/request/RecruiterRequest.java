package com.placement.portal.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RecruiterRequest {

    @NotNull(message = "Company ID is required")
    private Long companyId;

    @NotBlank(message = "Designation is required")
    private String designation;

    private String phone;
}
