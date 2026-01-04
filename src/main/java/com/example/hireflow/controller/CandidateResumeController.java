package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.ResumeUploadResponse;
import com.example.hireflow.service.ResumeService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "Candidate - Resume", description = "Resume upload by candidate")
@RestController
@RequestMapping("/candidate/resume")
public class CandidateResumeController {

    private final ResumeService resumeService;

    public CandidateResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @PreAuthorize("hasRole('CANDIDATE') and #candidateId == principal.id")
    @PostMapping(value = "/{candidateId}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    @Operation(summary = "Upload resume", description = "Upload resume file (PDF/DOC) for candidate")
    public ResponseEntity<ApiResponse<ResumeUploadResponse>> uploadResume(@PathVariable String candidateId,
                                                             @RequestParam("file") MultipartFile file) {
        ResumeUploadResponse response = resumeService.uploadResume(candidateId, file);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(HttpStatus.CREATED.value(), "Resume uploaded successfully", response));
    }
}
