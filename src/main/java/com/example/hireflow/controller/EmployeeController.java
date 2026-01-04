package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.CandidateSummaryResponse;
import com.example.hireflow.service.EmployeeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "Employee - Candidates", description = "Browse candidate profiles")

@RestController
@RequestMapping("/employee")
@PreAuthorize("hasRole('EMPLOYEE') or hasRole('ADMIN')")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }


    @GetMapping("/candidates/{employeeId}")
    public ResponseEntity<ApiResponse<List<CandidateSummaryResponse>>> candidates(
            @PathVariable String employeeId) {
        List<CandidateSummaryResponse> candidates = employeeService.getAllCandidates(employeeId);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Candidates retrieved successfully", candidates));
    }
}
