package com.example.hireflow.service;

import com.example.hireflow.dto.OrganizationRequest;
import com.example.hireflow.dto.OrganizationResponse;

public interface OrganizationService {
    OrganizationResponse createOrganization(String requesterId, OrganizationRequest request);

    OrganizationResponse getMyOrganization(String requesterId);
}
