package com.example.hireflow.service.impl;

import com.example.hireflow.dto.JobApplicationRequest;
import com.example.hireflow.dto.JobApplicationResponse;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.BadRequestException;
import com.example.hireflow.exception.ResourceNotFoundException;
import com.example.hireflow.model.Job;
import com.example.hireflow.model.JobApplication;
import com.example.hireflow.model.Resume;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.repository.JobApplicationRepository;
import com.example.hireflow.repository.JobRepository;
import com.example.hireflow.repository.ResumeRepository;
import com.example.hireflow.service.JobApplicationService;
import com.example.hireflow.service.NotificationService;
import com.example.hireflow.service.UserService;
import com.example.hireflow.util.ResourceIdUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobApplicationServiceImpl implements JobApplicationService {

    private final JobRepository jobRepository;
    private final ResumeRepository resumeRepository;
    private final JobApplicationRepository applicationRepository;
    private final UserService userService;
    private final NotificationService notificationService;

    public JobApplicationServiceImpl(JobRepository jobRepository,
                                     ResumeRepository resumeRepository,
                                     JobApplicationRepository applicationRepository,
                                     UserService userService,
                                     NotificationService notificationService) {
        this.jobRepository = jobRepository;
        this.resumeRepository = resumeRepository;
        this.applicationRepository = applicationRepository;
        this.userService = userService;
        this.notificationService = notificationService;
    }

    @Override
    public JobApplicationResponse applyToJob(String candidateId, JobApplicationRequest request) {
        User candidate = userService.getUser(candidateId);
        if (candidate.getRole() != Role.CANDIDATE) {
            throw new AccessDeniedException("Only candidates can apply");
        }

        Job job = jobRepository.findById(request.getJobId())
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        Resume resume = resumeRepository.findByUser(candidate)
                .orElseThrow(() -> new BadRequestException("Upload resume before applying"));

        if (applicationRepository.existsByJobAndCandidate(job, candidate)) {
            throw new BadRequestException("Already applied to this job");
        }

        JobApplication application = new JobApplication();
        application.setId(ResourceIdUtils.generateJobApplicationId(request.getJobId(),candidateId));
        application.setJob(job);
        application.setCandidate(candidate);
        application.setResume(resume);
        application.setStatus("APPLIED");
        application.setAppliedAt(LocalDateTime.now());

        applicationRepository.save(application);
        return mapToResponse(application);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getMyApplications(String candidateId) {
        User candidate = userService.getUser(candidateId);
        if (candidate.getRole() != Role.CANDIDATE) {
            throw new AccessDeniedException("Only candidates can view applications");
        }

        return applicationRepository.findByCandidate(candidate)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobApplicationResponse> getApplicationsForJob(String requesterId, String jobId) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee/admin can view applications");
        }

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        return applicationRepository.findByJob(job)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public JobApplicationResponse updateStatus(String requesterId, String applicationId, String status) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee/admin can update status");
        }

        JobApplication application = applicationRepository.findById(applicationId)
                .orElseThrow(() -> new ResourceNotFoundException("Application not found"));

        String oldStatus = application.getStatus();
        application.setStatus(status);
        applicationRepository.save(application);

        // Send notification if status changed to interview-related status
        if (!oldStatus.equals(status) && isInterviewStatus(status)) {
            String message = buildStatusMessage(status);
            notificationService.sendInterviewNotification(
                application.getJob(), 
                List.of(application), 
                message
            );
        }

        return mapToResponse(application);
    }

    private boolean isInterviewStatus(String status) {
        return status != null && (
            status.equalsIgnoreCase("SHORTLISTED") ||
            status.equalsIgnoreCase("INTERVIEW_SCHEDULED") ||
            status.equalsIgnoreCase("INTERVIEW_COMPLETED") ||
            status.equalsIgnoreCase("HIRED") ||
            status.equalsIgnoreCase("REJECTED")
        );
    }

    private String buildStatusMessage(String status) {
        switch (status.toUpperCase()) {
            case "SHORTLISTED":
                return "Congratulations! Your application has been shortlisted. We will contact you soon regarding the next steps.";
            case "INTERVIEW_SCHEDULED":
                return "Your interview has been scheduled. Please check your email for interview details and timing.";
            case "INTERVIEW_COMPLETED":
                return "Thank you for attending the interview. We will get back to you with the results soon.";
            case "HIRED":
                return "Congratulations! We are pleased to offer you the position. Welcome to the team!";
            case "REJECTED":
                return "Thank you for your interest. Unfortunately, we have decided to move forward with other candidates at this time.";
            default:
                return "Your application status has been updated to: " + status;
        }
    }

    private JobApplicationResponse mapToResponse(JobApplication app) {
        JobApplicationResponse response = new JobApplicationResponse();
        response.setApplicationId(app.getId());
        response.setJobTitle(app.getJob().getTitle());
        response.setCandidateName(app.getCandidate().getEmail());
        response.setStatus(app.getStatus());
        response.setAppliedAt(app.getAppliedAt());
        return response;
    }
}
