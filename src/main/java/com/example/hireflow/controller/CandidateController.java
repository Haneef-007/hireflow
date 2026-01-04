package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.CandidateProfileRequest;
import com.example.hireflow.dto.CandidateProfileResponse;
import com.example.hireflow.security.UserPrincipal;
import com.example.hireflow.service.CandidateProfileService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Candidate - Profile", description = "Candidate profile management")
@RestController
@RequestMapping("/candidate/profile")
public class CandidateController {

    private final CandidateProfileService service;

    public CandidateController(CandidateProfileService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<CandidateProfileResponse>> createOrUpdateProfile(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody CandidateProfileRequest request) {
        CandidateProfileResponse response = service.createOrUpdateProfile(principal.getId(), request);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Profile saved successfully", response));
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @GetMapping
    public ResponseEntity<ApiResponse<CandidateProfileResponse>> getProfile(@AuthenticationPrincipal UserPrincipal principal) {
        CandidateProfileResponse response = service.getProfile(principal.getId());
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Profile retrieved successfully", response));
    }
}
