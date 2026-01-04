package com.example.hireflow.service;

import com.example.hireflow.dto.CandidateSummaryResponse;
import java.util.List;

public interface EmployeeService {
    List<CandidateSummaryResponse> getAllCandidates(String employeeId);
}
