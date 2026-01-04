package com.example.hireflow.service;

import com.example.hireflow.dto.JobRequest;
import com.example.hireflow.dto.JobResponse;

import java.util.List;

public interface JobService {
    JobResponse createJob(String requesterId, JobRequest request);

    List<JobResponse> getJobsForOrganization(String requesterId);

    List<JobResponse> getAllJobs();

    void sendNotificationToAllApplicants(String requesterId, String jobId, String message);
}
