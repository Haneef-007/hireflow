package com.example.hireflow.repository;

import com.example.hireflow.model.Employee;
import com.example.hireflow.model.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, String> {
    Optional<Employee> findByUser(User user);
}
