package com.placement.portal.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationStatusUpdateRequest {

    @NotBlank(message = "Status is required (e.g. APPLIED, SHORTLISTED, REJECTED, ACCEPTED)")
    private String status;
}
