package com.example.hireflow.service.impl;

import com.example.hireflow.dto.ResumeUploadResponse;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.ResourceNotFoundException;
import com.example.hireflow.model.Resume;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.repository.ResumeRepository;
import com.example.hireflow.service.ResumeService;
import com.example.hireflow.service.UserService;
import com.example.hireflow.util.ResourceIdUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.*;
import java.time.LocalDateTime;

@Service
@Transactional
public class ResumeServiceImpl implements ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserService userService;

    public ResumeServiceImpl(ResumeRepository resumeRepository, UserService userService) {
        this.resumeRepository = resumeRepository;
        this.userService = userService;
    }

    @Override
    public ResumeUploadResponse uploadResume(String candidateId, MultipartFile file) {
        User candidate = userService.getUser(candidateId);
        if (candidate.getRole() != Role.CANDIDATE) {
            throw new AccessDeniedException("Only candidates can upload resume");
        }

        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Empty file upload");
        }

        String originalName = file.getOriginalFilename();
        if (originalName == null || originalName.isBlank()) {
            throw new IllegalArgumentException("Missing original filename");
        }

        String cleanName = StringUtils.cleanPath(originalName);
        if (cleanName.contains("..") || cleanName.contains("/") || cleanName.contains("\\")) {
            throw new IllegalArgumentException("Invalid filename: " + cleanName);
        }

        Path baseDir = Paths.get("uploads", "resumes").toAbsolutePath().normalize();
        try {
            Files.createDirectories(baseDir);
        } catch (IOException e) {
            throw new RuntimeException("Failed to create upload directory: " + baseDir, e);
        }

        Path target = baseDir.resolve(candidateId + "_" + cleanName).normalize();
        if (!target.startsWith(baseDir)) {
            throw new IllegalArgumentException("Invalid target path");
        }

        try (InputStream in = file.getInputStream()) {
            Files.copy(in, target, StandardCopyOption.REPLACE_EXISTING);
        } catch (IOException e) {
            throw new RuntimeException("Failed to save resume to " + target, e);
        }

        Resume resume = resumeRepository.findByUser(candidate).orElse(new Resume());
        resume.setId(candidateId);
        resume.setUser(candidate);
        resume.setFileName(cleanName);
        resume.setFileType(file.getContentType() == null ? "application/octet-stream" : file.getContentType());
        resume.setFilePath(target.toString());
        resume.setUploadedAt(LocalDateTime.now());

        resumeRepository.save(resume);

        ResumeUploadResponse response = new ResumeUploadResponse();
        response.setResumeId(resume.getId());
        response.setFileName(resume.getFileName());
        response.setUploadedAt(resume.getUploadedAt());
        return response;
    }

    @Override
    @Transactional(readOnly = true)
    public Resume getResumeForEmployee(String requesterId, String candidateId) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee or admin can view resumes");
        }

        User candidate = userService.getUser(candidateId);
        return resumeRepository.findByUser(candidate)
                .orElseThrow(() -> new ResourceNotFoundException("Resume not found"));
    }
}
