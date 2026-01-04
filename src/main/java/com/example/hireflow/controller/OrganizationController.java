package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.OrganizationRequest;
import com.example.hireflow.dto.OrganizationResponse;
import com.example.hireflow.service.OrganizationService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Organization", description = "Organization creation and retrieval")
@RestController
@RequestMapping("/organization")
public class OrganizationController {

    private final OrganizationService organizationService;

    public OrganizationController(OrganizationService organizationService) {
        this.organizationService = organizationService;
    }

    @PreAuthorize("hasRole('ADMIN') or (hasRole('EMPLOYEE') and #employeeId == principal.id)")
    @PostMapping("/{employeeId}")
    public ResponseEntity<ApiResponse<OrganizationResponse>> createOrganization(@PathVariable String employeeId,
                                                                   @Valid @RequestBody OrganizationRequest request) {
        OrganizationResponse response = organizationService.createOrganization(employeeId, request);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(HttpStatus.CREATED.value(), "Organization created successfully", response));
    }

    @PreAuthorize("hasRole('ADMIN') or (hasRole('EMPLOYEE') and #employeeId == principal.id)")
    @GetMapping("/{employeeId}")
    public ResponseEntity<ApiResponse<OrganizationResponse>> getMyOrganization(@PathVariable String employeeId) {
        OrganizationResponse response = organizationService.getMyOrganization(employeeId);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "Organization retrieved successfully", response));
    }
}
