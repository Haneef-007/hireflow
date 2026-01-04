package com.example.hireflow.service;

import com.example.hireflow.dto.EmployeeDTO;
import com.example.hireflow.dto.LoginDTO;
import com.example.hireflow.dto.LoginResponse;
import com.example.hireflow.dto.RegisterCandidateRequest;
import com.example.hireflow.model.User;

public interface AuthService {
    LoginResponse login(LoginDTO request);
    void registerCandidate(RegisterCandidateRequest request);
    void createEmployee(EmployeeDTO request, User admin);
}
