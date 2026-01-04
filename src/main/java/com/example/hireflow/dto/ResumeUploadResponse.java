package com.example.hireflow.dto;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ResumeUploadResponse {
    private String resumeId;
    private String fileName;
    private LocalDateTime uploadedAt;
}
