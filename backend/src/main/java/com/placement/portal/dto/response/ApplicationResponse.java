package com.placement.portal.dto.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApplicationResponse {
    private Long id;
    private Long studentId;
    private String studentName;
    private Long jobId;
    private String jobTitle;
    private Long resumeId;
    private String resumeTitle;
    private String status;
    private String coverLetter;
    private Integer interviewCount;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
