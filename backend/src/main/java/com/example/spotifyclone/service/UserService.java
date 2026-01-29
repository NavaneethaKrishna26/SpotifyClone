package com.example.spotifyclone.service;

import com.example.spotifyclone.dto.user.UpdateProfileRequest;
import com.example.spotifyclone.dto.user.UserProfileResponse;
import com.example.spotifyclone.entity.User;
import com.example.spotifyclone.exception.BadRequestException;
import com.example.spotifyclone.exception.NotFoundException;
import com.example.spotifyclone.repository.UserRepository;
import org.springframework.stereotype.Service;

/**
 * User-related business logic (profile view/update).
 */
@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User getUserByEmailOrThrow(String email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new NotFoundException("User not found"));
    }

    public UserProfileResponse getMyProfile(String email) {
        User user = getUserByEmailOrThrow(email);
        return new UserProfileResponse(user.getId(), user.getName(), user.getEmail());
    }

    public UserProfileResponse updateMyProfile(String email, UpdateProfileRequest request) {
        User user = getUserByEmailOrThrow(email);

        String newName = request.getName().trim();
        String newEmail = request.getEmail().trim().toLowerCase();

        // If email is changing, verify uniqueness.
        if (!newEmail.equals(user.getEmail()) && userRepository.existsByEmail(newEmail)) {
            throw new BadRequestException("Email already exists. Please use a different email.");
        }

        user.setName(newName);
        user.setEmail(newEmail);

        User saved = userRepository.save(user);
        return new UserProfileResponse(saved.getId(), saved.getName(), saved.getEmail());
    }
}

