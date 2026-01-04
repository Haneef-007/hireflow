package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.JobApplicationRequest;
import com.example.hireflow.dto.JobApplicationResponse;
import com.example.hireflow.security.UserPrincipal;
import com.example.hireflow.service.JobApplicationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Candidate - Job Applications", description = "Apply and view applied jobs")
@RestController
@RequestMapping("/candidate/applications")
public class CandidateJobApplicationController {

    private final JobApplicationService service;

    public CandidateJobApplicationController(JobApplicationService service) {
        this.service = service;
    }

    @PreAuthorize("hasRole('CANDIDATE')")
    @PostMapping
    public ResponseEntity<ApiResponse<JobApplicationResponse>> applyToJob(
            @AuthenticationPrincipal UserPrincipal principal,
            @Valid @RequestBody JobApplicationRequest request) {
        JobApplicationResponse response = service.applyToJob(principal.getId(), request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(HttpStatus.CREATED.value(), "Application submitted successfully", response));
    }

    @PreAuthorize("hasRole('CANDIDATE') and #candidateId == principal.id")
    @GetMapping("/{candidateId}")
    public ResponseEntity<ApiResponse<List<JobApplicationResponse>>> getMyApplications(@PathVariable String candidateId) {
        List<JobApplicationResponse> applications = service.getMyApplications(candidateId);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Applications retrieved successfully", applications));
    }
}
