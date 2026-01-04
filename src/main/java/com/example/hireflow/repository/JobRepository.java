package com.example.hireflow.repository;

import com.example.hireflow.model.Job;
import com.example.hireflow.model.Organization;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface JobRepository extends JpaRepository<Job, String> {
    List<Job> findByOrganization(Organization organization);
}
