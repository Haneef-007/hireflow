package com.example.hireflow.service;

import com.example.hireflow.dto.JobApplicationRequest;
import com.example.hireflow.dto.JobApplicationResponse;

import java.util.List;

public interface JobApplicationService {
    JobApplicationResponse applyToJob(String candidateId, JobApplicationRequest request);

    List<JobApplicationResponse> getMyApplications(String candidateId);

    List<JobApplicationResponse> getApplicationsForJob(String requesterId, String jobId);

    JobApplicationResponse updateStatus(String requesterId, String applicationId, String status);
}
