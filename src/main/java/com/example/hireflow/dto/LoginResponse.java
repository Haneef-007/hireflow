package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoginResponse {
    private String userId;
    private String role;
    private String message;
    private String accessToken;
}
