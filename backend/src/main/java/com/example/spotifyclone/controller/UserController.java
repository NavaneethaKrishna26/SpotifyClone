package com.example.spotifyclone.controller;

import com.example.spotifyclone.dto.user.UpdateProfileRequest;
import com.example.spotifyclone.dto.user.UserProfileResponse;
import com.example.spotifyclone.service.UserService;
import com.example.spotifyclone.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * User profile endpoints (protected).
 *
 * The user is identified by JWT -> SecurityContext -> email.
 */
@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/me")
    public ResponseEntity<UserProfileResponse> me() {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(userService.getMyProfile(email));
    }

    @PutMapping("/me")
    public ResponseEntity<UserProfileResponse> updateMe(@Valid @RequestBody UpdateProfileRequest request) {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(userService.updateMyProfile(email, request));
    }
}

