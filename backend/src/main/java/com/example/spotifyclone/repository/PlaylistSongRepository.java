package com.example.spotifyclone.repository;

import com.example.spotifyclone.entity.PlaylistSong;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface PlaylistSongRepository extends JpaRepository<PlaylistSong, Long> {
    List<PlaylistSong> findByPlaylistIdOrderByAddedAtDesc(Long playlistId);

    boolean existsByPlaylistIdAndSongId(Long playlistId, Long songId);

    void deleteByPlaylistIdAndSongId(Long playlistId, Long songId);

    void deleteByPlaylistId(Long playlistId);
}

