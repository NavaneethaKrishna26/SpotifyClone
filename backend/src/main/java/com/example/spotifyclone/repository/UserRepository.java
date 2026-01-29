package com.example.spotifyclone.repository;

import com.example.spotifyclone.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * Repository = database access layer.
 * Spring Data JPA generates the implementation automatically.
 */
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByEmail(String email);

    boolean existsByEmail(String email);
}

