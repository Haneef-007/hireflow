package com.example.hireflow.service;

import com.example.hireflow.model.Job;
import com.example.hireflow.model.JobApplication;

import java.util.List;

public interface NotificationService {
    void sendInterviewNotification(Job job, List<JobApplication> applications, String message);
    void sendNotificationToCandidate(String candidateEmail, String subject, String message);
}

