package com.example.spotifyclone.service;

import com.example.spotifyclone.dto.music.SongResponse;
import com.example.spotifyclone.entity.Album;
import com.example.spotifyclone.entity.Song;
import com.example.spotifyclone.repository.SongRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Song business logic.
 */
@Service
public class SongService {

    private final SongRepository songRepository;

    public SongService(SongRepository songRepository) {
        this.songRepository = songRepository;
    }

    public List<SongResponse> listSongs(String search) {
        List<Song> songs;

        if (search == null || search.trim().isEmpty()) {
            songs = songRepository.findAll();
        } else {
            songs = songRepository.findByTitleContainingIgnoreCase(search.trim());
        }

        return songs.stream().map(this::toSongResponse).toList();
    }

    public List<SongResponse> listSongsByAlbum(Long albumId) {
        return songRepository.findByAlbumId(albumId).stream().map(this::toSongResponse).toList();
    }

    public SongResponse toSongResponse(Song song) {
        Album album = song.getAlbum();

        Long albumId = (album != null) ? album.getId() : null;
        String albumTitle = (album != null) ? album.getTitle() : null;

        return new SongResponse(
                song.getId(),
                song.getTitle(),
                song.getAudioUrl(),
                song.getDurationSeconds(),
                song.getArtist().getId(),
                song.getArtist().getName(),
                albumId,
                albumTitle
        );
    }
}

