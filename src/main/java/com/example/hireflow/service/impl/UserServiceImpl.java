package com.example.hireflow.service.impl;

import com.example.hireflow.exception.AccessDeniedException;
import com.example.hireflow.exception.BadRequestException;
import com.example.hireflow.exception.ResourceNotFoundException;
import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;
import com.example.hireflow.model.enums.UserStatus;
import com.example.hireflow.repository.UserRepository;
import com.example.hireflow.service.UserService;
import com.example.hireflow.util.ResourceIdUtils;
import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Transactional
@Slf4j
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public User createUser(String email, String rawPassword, Role role) {
        if (userRepository.existsByEmail(email)) {
            throw new BadRequestException("Email already exists");
        }

        User user = new User();
        log.info(role.toString());
        user.setId(ResourceIdUtils.generateUserResourceId(role.toString(), email));
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(rawPassword));
        user.setRole(role);
        user.setStatus(UserStatus.ACTIVE);
        return userRepository.save(user);
    }

    @Override
    public User getUser(String id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
    }

    @Override
    public void deactivateUser(String id, User admin) {
        if (admin.getRole() != Role.ADMIN) {
            throw new AccessDeniedException("Only admin can deactivate users");
        }

        User user = getUser(id);
        user.setStatus(UserStatus.INACTIVE);
        userRepository.save(user);
    }

    public void ensureAdmin(String email, String password) {
        if (!userRepository.existsByEmail(email)) {
            createUser(email, password, Role.ADMIN);
        }
    }

}