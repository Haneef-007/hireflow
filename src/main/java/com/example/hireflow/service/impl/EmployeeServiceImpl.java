package com.example.hireflow.service.impl;

import com.example.hireflow.dto.CandidateSummaryResponse;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.model.User;
import com.example.hireflow.model.CandidateProfile;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.repository.CandidateProfileRepository;
import com.example.hireflow.service.EmployeeService;
import com.example.hireflow.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final CandidateProfileRepository candidateProfileRepository;
    private final UserService userService;

    public EmployeeServiceImpl(CandidateProfileRepository candidateProfileRepository, UserService userService) {
        this.candidateProfileRepository = candidateProfileRepository;
        this.userService = userService;
    }

    @Override
    public List<CandidateSummaryResponse> getAllCandidates(String requesterId) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee or admin can view candidates");
        }

        return candidateProfileRepository.findAll()
                .stream()
                .map(this::mapToSummary)
                .collect(Collectors.toList());
    }

    private CandidateSummaryResponse mapToSummary(CandidateProfile profile) {
        CandidateSummaryResponse response = new CandidateSummaryResponse();
        response.setUserId(profile.getUser().getId());
        response.setFirstName(profile.getFirstName());
        response.setLastName(profile.getLastName());
        response.setExperienceYears(profile.getExperienceYears());
        response.setSkills(profile.getSkills());
        return response;
    }
}