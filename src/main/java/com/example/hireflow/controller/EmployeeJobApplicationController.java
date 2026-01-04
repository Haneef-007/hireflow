package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.JobApplicationRequest;
import com.example.hireflow.dto.JobApplicationResponse;
import com.example.hireflow.security.UserPrincipal;
import com.example.hireflow.service.JobApplicationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Employee - Job Applications", description = "View applicants and update status")
@RestController
@RequestMapping("/employee/job-applications")
@PreAuthorize("hasRole('EMPLOYEE') or hasRole('ADMIN')")
public class EmployeeJobApplicationController {

    private final JobApplicationService jobApplicationService;

    public EmployeeJobApplicationController(JobApplicationService jobApplicationService) {
        this.jobApplicationService = jobApplicationService;
    }

    /**
     * View all applications for a specific job (EMPLOYEE / ADMIN)
     */
    @GetMapping("/job/{jobId}")
    public ResponseEntity<ApiResponse<List<JobApplicationResponse>>> getApplicationsForJob(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable String jobId
    ) {
        List<JobApplicationResponse> responses =
                jobApplicationService.getApplicationsForJob(principal.getId(), jobId);

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "Applications fetched", responses)
        );
    }

    /**
     * Update application status (SHORTLISTED / REJECTED / HIRED)
     */
    @PatchMapping("/{applicationId}/status")
    public ResponseEntity<ApiResponse<JobApplicationResponse>> updateStatus(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable String applicationId,
            @RequestParam String status
    ) {
        JobApplicationResponse response =
                jobApplicationService.updateStatus(principal.getId(), applicationId, status);

        return ResponseEntity.ok(
                ApiResponse.of(HttpStatus.OK.value(), "Application status updated", response)
        );
    }
}
