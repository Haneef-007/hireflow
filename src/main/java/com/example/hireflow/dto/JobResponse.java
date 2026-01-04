package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class JobResponse {
    private String id;
    private String title;
    private String description;
    private String location;
    private String employmentType;
    private String organizationName;
    private LocalDate effectiveDate;
    private LocalDate expiryDate;
    private LocalDateTime createdAt;
    private Long applicationCount;
}
