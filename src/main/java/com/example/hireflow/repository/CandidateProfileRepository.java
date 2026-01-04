package com.example.hireflow.repository;

import com.example.hireflow.model.CandidateProfile;
import com.example.hireflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CandidateProfileRepository extends JpaRepository<CandidateProfile, String> {
    Optional<CandidateProfile> findByUser(User user);
    boolean existsByUser(User user);
}
