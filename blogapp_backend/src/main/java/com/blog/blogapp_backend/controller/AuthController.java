package com.blog.blogapp_backend.controller;

import com.blog.blogapp_backend.models.User;
import com.blog.blogapp_backend.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<?> registerUser(@RequestBody User signupRequest) {
        try {
            User saved = authService.register(signupRequest);

            return ResponseEntity.ok(Map.of(
                    "message", "User registered successfully",
                    "username", saved.getUsername(),
                    "role", saved.getRole().name()
            ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
