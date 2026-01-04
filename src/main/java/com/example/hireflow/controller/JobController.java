package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.JobRequest;
import com.example.hireflow.dto.JobResponse;
import com.example.hireflow.security.UserPrincipal;
import com.example.hireflow.service.JobService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Jobs", description = "Job creation and job listing")
@RestController
@RequestMapping("/jobs")
public class JobController {

    private final JobService jobService;

    public JobController(JobService jobService) {
        this.jobService = jobService;
    }

    @PreAuthorize("hasRole('ADMIN') or (hasRole('EMPLOYEE') and #employeeId == principal.id)")
    @PostMapping("/{employeeId}")
    public ResponseEntity<ApiResponse<JobResponse>> createJob(@PathVariable String employeeId,
                                                 @Valid @RequestBody JobRequest request) {
        JobResponse response = jobService.createJob(employeeId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(HttpStatus.CREATED.value(), "Job created successfully", response));
    }

    @PreAuthorize("hasRole('ADMIN') or (hasRole('EMPLOYEE') and #employeeId == principal.id)")
    @GetMapping("/organization/{employeeId}")
    public ResponseEntity<ApiResponse<List<JobResponse>>> getJobsForOrganization(@PathVariable String employeeId) {
        List<JobResponse> jobs = jobService.getJobsForOrganization(employeeId);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Jobs retrieved successfully", jobs));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<JobResponse>>> getAllJobs() {
        List<JobResponse> jobs = jobService.getAllJobs();
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "All jobs retrieved successfully", jobs));
    }

    @PreAuthorize("hasRole('ADMIN') or hasRole('EMPLOYEE')")
    @PostMapping("/{jobId}/notify-applicants")
    public ResponseEntity<ApiResponse<Void>> notifyApplicants(
            @AuthenticationPrincipal UserPrincipal principal,
            @PathVariable String jobId,
            @RequestParam(required = false, defaultValue = "We have an important update regarding your application. Please check your email for details.") String message) {
        jobService.sendNotificationToAllApplicants(principal.getId(), jobId, message);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Notifications sent to all applicants"));
    }
}
