package com.example.hireflow.service;

import com.example.hireflow.model.User;
import com.example.hireflow.model.enums.Role;

public interface UserService {
    User createUser(String email, String rawPassword, Role role);

    User getUser(String id);

    void deactivateUser(String id, User admin);
}
