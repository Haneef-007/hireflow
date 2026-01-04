package com.example.hireflow.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OrganizationRequest {

    @NotBlank
    @Size(min = 2, max = 200)
    private String name;

    @NotBlank
    private String email;

    @Size(max = 2000)
    private String description;

    @Size(max = 300)
    private String website;
}
