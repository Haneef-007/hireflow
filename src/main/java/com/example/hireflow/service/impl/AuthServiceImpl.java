package com.example.hireflow.service.impl;

import com.example.hireflow.dto.EmployeeDTO;
import com.example.hireflow.dto.LoginDTO;
import com.example.hireflow.dto.LoginResponse;
import com.example.hireflow.dto.RegisterCandidateRequest;
import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.BadRequestException;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.model.enums.UserStatus;
import com.example.hireflow.repository.UserRepository;
import com.example.hireflow.security.JwtService;
import com.example.hireflow.security.UserPrincipal;
import com.example.hireflow.service.AuthService;
import com.example.hireflow.service.UserService;
import jakarta.transaction.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final UserService userService;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthServiceImpl(UserRepository userRepository,
                           UserService userService,
                           PasswordEncoder passwordEncoder,
                           JwtService jwtService) {
        this.userRepository = userRepository;
        this.userService = userService;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public LoginResponse login(LoginDTO request) {
        User user = userRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new BadRequestException("Invalid credentials"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new BadRequestException("Invalid credentials");
        }

        if (user.getStatus() != UserStatus.ACTIVE) {
            throw new BadRequestException("User is inactive");
        }

        UserPrincipal principal = UserPrincipal.from(user);
        String token = jwtService.generateToken(principal);

        LoginResponse response = new LoginResponse();
        response.setUserId(user.getId());
        response.setRole(user.getRole().name());
        response.setMessage("Login successful");
        response.setAccessToken(token);
        return response;
    }

    @Override
    public void registerCandidate(RegisterCandidateRequest request) {
        userService.createUser(request.getEmail(), request.getPassword(), Role.CANDIDATE);
    }

    @Override
    public void createEmployee(EmployeeDTO request, User admin) {
        if (admin.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only admin can create employee");
        }

        userService.createUser(request.getEmail(), request.getPassword(), Role.EMPLOYEE);
    }
}
