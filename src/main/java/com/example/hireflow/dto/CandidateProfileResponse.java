package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CandidateProfileResponse {
    private String id;
    private String userId;
    private String firstName;
    private String lastName;
    private String summary;
    private Integer experienceYears;
    private String skills;
    private String phoneNumber;
    private String alternateEmail;
    private Integer noticePeriodDays;
}