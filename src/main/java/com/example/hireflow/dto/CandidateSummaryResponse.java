package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateSummaryResponse {
    private String userId;
    private String firstName;
    private String lastName;
    private Integer experienceYears;
    private String skills;
}
