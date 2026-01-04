package com.example.hireflow.controller;

import com.example.hireflow.dto.*;
import com.example.hireflow.service.AuthService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Authentication", description = "Login and candidate registration")
@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/login")
    public ResponseEntity<ApiResponse<LoginResponse>> login(@Valid @RequestBody LoginDTO request) {
        LoginResponse response = authService.login(request);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Login successful", response));
    }

    @PostMapping("/register/candidate")
    public ResponseEntity<ApiResponse<Void>> registerCandidate(@Valid @RequestBody RegisterCandidateRequest request) {
        authService.registerCandidate(request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(HttpStatus.CREATED.value(), "Candidate registered successfully"));
    }
}
