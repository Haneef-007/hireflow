package com.example.hireflow.repository;

import com.example.hireflow.model.Job;
import com.example.hireflow.model.User;
import com.example.hireflow.model.JobApplication;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobApplicationRepository extends JpaRepository<JobApplication, String> {
    boolean existsByJobAndCandidate(Job job, User candidate);

    List<JobApplication> findByCandidate(User candidate);

    List<JobApplication> findByJob(Job job);
}
