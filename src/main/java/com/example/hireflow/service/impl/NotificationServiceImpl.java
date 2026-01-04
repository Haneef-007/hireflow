package com.example.hireflow.service.impl;

import com.example.hireflow.model.Job;
import com.example.hireflow.model.JobApplication;
import com.example.hireflow.service.NotificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationServiceImpl implements NotificationService {

    private static final Logger logger = LoggerFactory.getLogger(NotificationServiceImpl.class);

    @Override
    public void sendInterviewNotification(Job job, List<JobApplication> applications, String message) {
        logger.info("Sending interview notifications for job: {} to {} candidates", 
            job.getId(), applications.size());
        
        for (JobApplication application : applications) {
            String candidateEmail = application.getCandidate().getEmail();
            String subject = String.format("Interview Update - %s", job.getTitle());
            String notificationMessage = String.format(
                "Dear Candidate,\n\n" +
                "Regarding your application for the position: %s\n\n" +
                "%s\n\n" +
                "Job Details:\n" +
                "Title: %s\n" +
                "Organization: %s\n" +
                "Location: %s\n\n" +
                "Best regards,\n" +
                "HireFlow Team",
                job.getTitle(),
                message,
                job.getTitle(),
                job.getOrganization().getName(),
                job.getLocation()
            );
            
            sendNotificationToCandidate(candidateEmail, subject, notificationMessage);
        }
        
        logger.info("Successfully sent interview notifications to {} candidates for job: {}", 
            applications.size(), job.getId());
    }

    @Override
    public void sendNotificationToCandidate(String candidateEmail, String subject, String message) {
        // TODO: Integrate with email service (e.g., Spring Mail, SendGrid, AWS SES)
        // For now, logging the notification
        logger.info("=== NOTIFICATION ===");
        logger.info("To: {}", candidateEmail);
        logger.info("Subject: {}", subject);
        logger.info("Message: {}", message);
        logger.info("===================");
        
        // In production, this would send an actual email:
        // emailService.sendEmail(candidateEmail, subject, message);
    }
}

