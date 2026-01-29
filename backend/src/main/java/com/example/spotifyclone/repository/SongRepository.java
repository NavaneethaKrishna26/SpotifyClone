package com.example.spotifyclone.repository;

import com.example.spotifyclone.entity.Song;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SongRepository extends JpaRepository<Song, Long> {
    List<Song> findByTitleContainingIgnoreCase(String title);

    List<Song> findByAlbumId(Long albumId);
}

