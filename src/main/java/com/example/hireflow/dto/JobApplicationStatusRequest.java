package com.example.hireflow.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class JobApplicationStatusRequest {

    @NotBlank
    private String status;
}
