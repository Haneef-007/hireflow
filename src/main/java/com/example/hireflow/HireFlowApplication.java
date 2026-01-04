package com.example.hireflow;

import com.example.hireflow.model.enums.Role;
import com.example.hireflow.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HireFlowApplication {

    public static void main(String[] args) {
        SpringApplication.run(HireFlowApplication.class, args);
    }

     @Bean
     CommandLineRunner seedAdmin(UserService userService) {
         return args -> {
             try {
                 userService.createUser("admin@hireflow.com", "admin@123", Role.ADMIN);
             } catch (Exception ignored) {
             }
         };
     }
}