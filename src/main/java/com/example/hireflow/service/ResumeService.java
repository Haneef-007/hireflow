package com.example.hireflow.service;

import com.example.hireflow.dto.ResumeUploadResponse;
import com.example.hireflow.model.Resume;
import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {
    ResumeUploadResponse uploadResume(String candidateId, MultipartFile file);

    Resume getResumeForEmployee(String requesterId, String candidateId);
}
