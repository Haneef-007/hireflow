package com.example.hireflow.controller;

import com.example.hireflow.dto.ApiResponse;
import com.example.hireflow.dto.EmployeeDTO;
import com.example.hireflow.model.User;
import com.example.hireflow.security.UserPrincipal;
import com.example.hireflow.service.AuthService;
import com.example.hireflow.service.UserService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@Tag(name = "Admin - User Management", description = "Create and manage employee accounts")
@RestController
@RequestMapping("/admin/users")
public class AdminUserController {

    private final AuthService authService;
    private final UserService userService;

    public AdminUserController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @PostMapping("/employee")
    public ResponseEntity<ApiResponse<Void>> createEmployee(@AuthenticationPrincipal UserPrincipal principal,
                                                            @Valid @RequestBody EmployeeDTO request) {
        User admin = userService.getUser(principal.getId());
        authService.createEmployee(request, admin);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.of(HttpStatus.CREATED.value(), "Employee created successfully"));
    }

    @PutMapping("/{id}/deactivate")
    public ResponseEntity<ApiResponse<Void>> deactivate(@AuthenticationPrincipal UserPrincipal principal,
                                                        @PathVariable String id) {
        User admin = userService.getUser(principal.getId());
        userService.deactivateUser(id, admin);
        return ResponseEntity.ok(ApiResponse.of(HttpStatus.OK.value(), "User deactivated"));
    }
}
