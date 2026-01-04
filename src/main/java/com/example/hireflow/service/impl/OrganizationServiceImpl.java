package com.example.hireflow.service.impl;

import com.example.hireflow.dto.OrganizationRequest;
import com.example.hireflow.dto.OrganizationResponse;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.BadRequestException;
import com.example.hireflow.exception.ResourceNotFoundException;
import com.example.hireflow.model.Organization;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.repository.OrganizationRepository;
import com.example.hireflow.service.OrganizationService;
import com.example.hireflow.service.UserService;
import com.example.hireflow.util.ResourceIdUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@Transactional
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final UserService userService;

    public OrganizationServiceImpl(OrganizationRepository organizationRepository, UserService userService) {
        this.organizationRepository = organizationRepository;
        this.userService = userService;
    }

    @Override
    public OrganizationResponse createOrganization(String requesterId, OrganizationRequest request) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee or admin can create organization");
        }

        if (organizationRepository.existsByName(request.getName())) {
            throw new BadRequestException("Organization name already exists");
        }

//        if (organizationRepository.findByCreatedBy(requester).isPresent()) {
//            throw new BadRequestException("User already owns an organization");
//        }

        Organization organization = new Organization();
        organization.setId(ResourceIdUtils.generateOrganizationResourceId(request.getEmail()));
        organization.setName(request.getName());
        organization.setEmail(request.getEmail());
        organization.setDescription(request.getDescription());
        organization.setWebsite(request.getWebsite());
        organization.setCreatedBy(requester);
        organization.setCreatedAt(LocalDateTime.now());

        organizationRepository.save(organization);
        return mapToResponse(organization);
    }

    @Override
    @Transactional(readOnly = true)
    public OrganizationResponse getMyOrganization(String requesterId) {
        User requester = userService.getUser(requesterId);
        if (requester.getRole() != Role.EMPLOYEE && requester.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only employee or admin can view organization");
        }

        Organization organization = organizationRepository.findByCreatedBy(requester)
                .orElseThrow(() -> new ResourceNotFoundException("Organization not found"));

        return mapToResponse(organization);
    }

    private OrganizationResponse mapToResponse(Organization organization) {
        OrganizationResponse response = new OrganizationResponse();
        response.setId(organization.getId());
        response.setName(organization.getName());
        response.setDescription(organization.getDescription());
        response.setWebsite(organization.getWebsite());
        response.setCreatedAt(organization.getCreatedAt());
        return response;
    }
}
