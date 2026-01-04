package com.example.hireflow.repository;

import com.example.hireflow.model.Resume;
import com.example.hireflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ResumeRepository extends JpaRepository<Resume, String> {
    Optional<Resume> findByUser(User user);

    boolean existsByUser(User user);
}
