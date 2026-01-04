package com.example.hireflow.controller;

import com.example.hireflow.model.Resume;
import com.example.hireflow.service.ResumeService;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.core.io.FileSystemResource;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.io.File;

@Tag(name = "Employee - Resume Access", description = "View candidate resumes")


@RestController
@RequestMapping("/employee/resume")
public class EmployeeResumeController {

    private final ResumeService resumeService;

    public EmployeeResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PreAuthorize("hasRole('EMPLOYEE') or hasRole('ADMIN')")
    @GetMapping("/{employeeId}/{candidateId}")
    public ResponseEntity<FileSystemResource> viewResume(
            @PathVariable String employeeId,
            @PathVariable String candidateId) {

        Resume resume = resumeService.getResumeForEmployee(employeeId, candidateId);
        return ResponseEntity.ok(new FileSystemResource(new File(resume.getFilePath())));
    }
}
