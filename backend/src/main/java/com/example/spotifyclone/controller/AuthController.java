package com.example.spotifyclone.controller;

import com.example.spotifyclone.dto.auth.AuthResponse;
import com.example.spotifyclone.dto.auth.LoginRequest;
import com.example.spotifyclone.dto.auth.RegisterRequest;
import com.example.spotifyclone.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Auth endpoints.
 *
 * NOTE about logout:
 * - With JWT stored in localStorage, "logout" is simply deleting the token on frontend.
 * - The backend does not need a logout endpoint for this beginner project.
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody RegisterRequest request) {
        return ResponseEntity.ok(authService.register(request));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody LoginRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }
}

