package com.example.hireflow.service.impl;

import com.example.hireflow.dto.CandidateProfileRequest;
import com.example.hireflow.dto.CandidateProfileResponse;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.ResourceNotFoundException;
import com.example.hireflow.model.CandidateProfile;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.repository.CandidateProfileRepository;
import com.example.hireflow.service.CandidateProfileService;
import com.example.hireflow.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class CandidateProfileServiceImpl implements CandidateProfileService {

    private final CandidateProfileRepository repository;
    private final UserService userService;

    public CandidateProfileServiceImpl(CandidateProfileRepository repository, UserService userService) {
        this.repository = repository;
        this.userService = userService;
    }

    @Override
    public CandidateProfileResponse createOrUpdateProfile(String userId, CandidateProfileRequest request) {
        User user = userService.getUser(userId);
        if (user.getRole() != Role.CANDIDATE) {
            throw new AccessDeniedException("Only candidates can manage profiles");
        }

        CandidateProfile profile = repository.findByUser(user).orElse(new CandidateProfile());
        profile.setUser(user);
        profile.setId(user.getId());
        profile.setFirstName(request.getFirstName());
        profile.setLastName(request.getLastName());
        profile.setSummary(request.getSummary());
        profile.setExperienceYears(request.getExperienceYears());
        profile.setSkills(request.getSkills());
        profile.setPhoneNumber(request.getPhoneNumber());
        profile.setAlternateEmail(request.getAlternateEmail());
        profile.setNoticePeriodDays(request.getNoticePeriodDays());

        repository.save(profile);
        return mapToResponse(profile);
    }

    @Override
    public CandidateProfileResponse getProfile(String userId) {
        User user = userService.getUser(userId);
        if (user.getRole() != Role.CANDIDATE) {
            throw new AccessDeniedException("Only candidates can view profiles");
        }

        CandidateProfile profile = repository.findByUser(user)
                .orElseThrow(() -> new ResourceNotFoundException("Profile not found"));

        return mapToResponse(profile);
    }

    private CandidateProfileResponse mapToResponse(CandidateProfile profile) {
        CandidateProfileResponse response = new CandidateProfileResponse();
        response.setId(profile.getId());
        response.setUserId(profile.getUser().getId());
        response.setFirstName(profile.getFirstName());
        response.setLastName(profile.getLastName());
        response.setSummary(profile.getSummary());
        response.setExperienceYears(profile.getExperienceYears());
        response.setSkills(profile.getSkills());
        response.setPhoneNumber(profile.getPhoneNumber());
        response.setAlternateEmail(profile.getAlternateEmail());
        response.setNoticePeriodDays(profile.getNoticePeriodDays());
        return response;
    }
}
