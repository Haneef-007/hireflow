package com.example.hireflow.service.impl;

import com.example.hireflow.dto.JobRequest;
import com.example.hireflow.dto.JobResponse;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.BadRequestException;
import com.example.hireflow.exception.ResourceNotFoundException;
import com.example.hireflow.model.Job;
import com.example.hireflow.model.JobApplication;
import com.example.hireflow.model.Organization;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.repository.JobApplicationRepository;
import com.example.hireflow.repository.JobRepository;
import com.example.hireflow.repository.OrganizationRepository;
import com.example.hireflow.service.JobService;
import com.example.hireflow.service.NotificationService;
import com.example.hireflow.service.UserService;
import com.example.hireflow.util.ResourceIdUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;
    private final OrganizationRepository organizationRepository;
    private final UserService userService;
    private final JobApplicationRepository jobApplicationRepository;
    private final NotificationService notificationService;

    public JobServiceImpl(JobRepository jobRepository, 
                         OrganizationRepository organizationRepository, 
                         UserService userService,
                         JobApplicationRepository jobApplicationRepository,
                         NotificationService notificationService) {
        this.jobRepository = jobRepository;
        this.organizationRepository = organizationRepository;
        this.userService = userService;
        this.jobApplicationRepository = jobApplicationRepository;
        this.notificationService = notificationService;
    }

    @Override
    public JobResponse createJob(String requesterId, JobRequest request) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee or admin can create jobs");
        }

        // Validate dates
        if (request.getEffectiveDate().isAfter(request.getExpiryDate())) {
            throw new BadRequestException("Effective date must be before expiry date");
        }

        if (request.getEffectiveDate().isBefore(LocalDate.now())) {
            throw new BadRequestException("Effective date cannot be in the past");
        }

        Organization organization = organizationRepository.findByCreatedBy(requester)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found"));

        Job job = new Job();
        job.setId(ResourceIdUtils.generateJobId(new Date(Instant.now().toEpochMilli())));
        job.setTitle(request.getTitle());
        job.setDescription(request.getDescription());
        job.setLocation(request.getLocation());
        job.setEmploymentType(request.getEmploymentType());
        job.setRequiredSkills(request.getRequiredSkills());
        job.setExperience(request.getExperience());
        job.setOrganization(organization);
        job.setEffectiveDate(request.getEffectiveDate());
        job.setExpiryDate(request.getExpiryDate());
        job.setCreatedAt(LocalDateTime.now());

        jobRepository.save(job);
        return mapToResponse(job);
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getJobsForOrganization(String requesterId) {
        User requester = userService.getUser(requesterId);
        Organization organization = organizationRepository.findByCreatedBy(requester)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found"));

        return jobRepository.findByOrganization(organization)
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<JobResponse> getAllJobs() {
        return jobRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void sendNotificationToAllApplicants(String requesterId, String jobId, String message) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee or admin can send notifications");
        }

        Job job = jobRepository.findById(jobId)
                .orElseThrow(() -> new ResourceNotFoundException("Job not found"));

        List<JobApplication> applications = jobApplicationRepository.findByJob(job);
        
        if (applications.isEmpty()) {
            throw new BadRequestException("No applications found for this job");
        }

        notificationService.sendInterviewNotification(job, applications, message);
    }

    private JobResponse mapToResponse(Job job) {
        JobResponse response = new JobResponse();
        response.setId(job.getId());
        response.setTitle(job.getTitle());
        response.setDescription(job.getDescription());
        response.setLocation(job.getLocation());
        response.setEmploymentType(job.getEmploymentType());
        response.setOrganizationName(job.getOrganization().getName());
        response.setEffectiveDate(job.getEffectiveDate());
        response.setExpiryDate(job.getExpiryDate());
        response.setCreatedAt(job.getCreatedAt());
        
        // Count applications for this job
        long applicationCount = jobApplicationRepository.findByJob(job).size();
        response.setApplicationCount(applicationCount);
        
        return response;
    }
}
