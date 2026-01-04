package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class OrganizationResponse {
    private String id;
    private String name;
    private String description;
    private String website;
    private LocalDateTime createdAt;
}
