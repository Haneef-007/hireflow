package com.example.hireflow.dto;

import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateProfileRequest {

    @NotBlank
    @Size(min = 2, max = 50)
    private String firstName;

    @NotBlank
    @Size(min = 1, max = 50)
    private String lastName;

    @Size(max = 2000)
    private String summary;

    @Min(0)
    @Max(60)
    private Integer experienceYears;

    @Size(max = 1000)
    private String skills;

    @NotBlank
    @Pattern(regexp = "^(\\+\\d{1,3}[- ]?)?\\d{10,15}$")
    private String phoneNumber;

    @Email
    @Size(max = 254)
    private String alternateEmail;

    @NotNull
    @Min(0)
    @Max(180)
    private Integer noticePeriodDays;
}
