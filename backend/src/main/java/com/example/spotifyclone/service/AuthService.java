package com.example.spotifyclone.service;

import com.example.spotifyclone.dto.auth.AuthResponse;
import com.example.spotifyclone.dto.auth.LoginRequest;
import com.example.spotifyclone.dto.auth.RegisterRequest;
import com.example.spotifyclone.entity.User;
import com.example.spotifyclone.exception.BadRequestException;
import com.example.spotifyclone.repository.UserRepository;
import com.example.spotifyclone.security.JwtService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

/**
 * AuthService contains the business logic for:
 * - register
 * - login
 *
 * Controller calls this service, not the repository directly.
 */
@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public AuthResponse register(RegisterRequest request) {
        String emailLower = request.getEmail().trim().toLowerCase();

        if (userRepository.existsByEmail(emailLower)) {
            throw new BadRequestException("Email already exists. Please login instead.");
        }

        String passwordHash = passwordEncoder.encode(request.getPassword());
        User user = new User(request.getName().trim(), emailLower, passwordHash);
        User saved = userRepository.save(user);

        String token = jwtService.generateToken(saved.getEmail());
        return new AuthResponse(token, saved.getId(), saved.getName(), saved.getEmail());
    }

    public AuthResponse login(LoginRequest request) {
        String emailLower = request.getEmail().trim().toLowerCase();

        User user = userRepository.findByEmail(emailLower)
                .orElseThrow(() -> new BadRequestException("Invalid email or password"));

        boolean passwordOk = passwordEncoder.matches(request.getPassword(), user.getPasswordHash());
        if (!passwordOk) {
            throw new BadRequestException("Invalid email or password");
        }

        String token = jwtService.generateToken(user.getEmail());
        return new AuthResponse(token, user.getId(), user.getName(), user.getEmail());
    }
}

