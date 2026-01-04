package com.example.hireflow.repository;

import com.example.hireflow.model.Organization;
import com.example.hireflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface OrganizationRepository extends JpaRepository<Organization, String> {
    boolean existsByName(String name);

    Optional<Organization> findByCreatedBy(User user);
}
