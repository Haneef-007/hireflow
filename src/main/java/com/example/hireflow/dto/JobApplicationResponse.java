package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class JobApplicationResponse {
    private String applicationId;
    private String jobTitle;
    private String candidateName;
    private String status;
    private LocalDateTime appliedAt;
}
