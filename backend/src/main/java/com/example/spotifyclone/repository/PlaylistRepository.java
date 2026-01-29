package com.example.spotifyclone.repository;

import com.example.spotifyclone.entity.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PlaylistRepository extends JpaRepository<Playlist, Long> {
    List<Playlist> findByOwnerEmail(String ownerEmail);

    Optional<Playlist> findByIdAndOwnerEmail(Long id, String ownerEmail);
}

