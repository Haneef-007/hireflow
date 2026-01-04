package com.example.hireflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
public class JobRequest {

    @NotBlank
    @Size(min = 2, max = 200)
    private String title;

    @NotBlank
    @Size(min = 10, max = 2000)
    private String description;

    @Size(max = 500)
    private String requiredSkills;

    @Size(max = 100)
    private String experience;

    @Size(max = 120)
    private String location;

    @NotBlank
    private String employmentType;

    @NotNull(message = "Effective date is required")
    private LocalDate effectiveDate;

    @NotNull(message = "Expiry date is required")
    private LocalDate expiryDate;
}
