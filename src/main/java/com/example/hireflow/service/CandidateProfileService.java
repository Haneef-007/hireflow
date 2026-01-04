package com.example.hireflow.service;

import com.example.hireflow.dto.CandidateProfileRequest;
import com.example.hireflow.dto.CandidateProfileResponse;


public interface CandidateProfileService {
    CandidateProfileResponse createOrUpdateProfile(String userId, CandidateProfileRequest request);

    CandidateProfileResponse getProfile(String userId);
}
