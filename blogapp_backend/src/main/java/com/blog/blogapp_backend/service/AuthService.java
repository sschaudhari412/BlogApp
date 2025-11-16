package com.blog.blogapp_backend.service;

import com.blog.blogapp_backend.models.Role;
import com.blog.blogapp_backend.models.User;
import com.blog.blogapp_backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public User register(User signupRequest) {
    	
    	
    	 System.out.println("Incoming signup request: " + signupRequest);

        if (signupRequest.getUsername() == null || signupRequest.getUsername().isBlank()
                || signupRequest.getPassword() == null || signupRequest.getPassword().isBlank()
                || signupRequest.getEmail() == null || signupRequest.getEmail().isBlank()) {
            throw new IllegalArgumentException("All fields are required");
        }

        if (userRepository.existsByUsername(signupRequest.getUsername())) {
            throw new IllegalArgumentException("Username already taken");
        }

        if (userRepository.existsByEmail(signupRequest.getEmail())) {
            throw new IllegalArgumentException("Email already registered");
        }

        signupRequest.setPassword(passwordEncoder.encode(signupRequest.getPassword()));

        // Default role if not provided
        if (signupRequest.getRole() == null) {
            signupRequest.setRole(Role.ROLE_VIEWER);
        }

        return userRepository.save(signupRequest);
    }
}
