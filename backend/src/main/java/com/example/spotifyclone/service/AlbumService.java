package com.example.spotifyclone.service;

import com.example.spotifyclone.dto.music.AlbumDetailResponse;
import com.example.spotifyclone.dto.music.AlbumResponse;
import com.example.spotifyclone.dto.music.SongResponse;
import com.example.spotifyclone.entity.Album;
import com.example.spotifyclone.exception.NotFoundException;
import com.example.spotifyclone.repository.AlbumRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Album business logic.
 */
@Service
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final SongService songService;

    public AlbumService(AlbumRepository albumRepository, SongService songService) {
        this.albumRepository = albumRepository;
        this.songService = songService;
    }

    public List<AlbumResponse> listAlbums(String search) {
        List<Album> albums;

        if (search == null || search.trim().isEmpty()) {
            albums = albumRepository.findAll();
        } else {
            albums = albumRepository.findByTitleContainingIgnoreCase(search.trim());
        }

        return albums.stream().map(this::toAlbumResponse).toList();
    }

    public AlbumDetailResponse getAlbumDetails(Long albumId) {
        Album album = albumRepository.findById(albumId)
                .orElseThrow(() -> new NotFoundException("Album not found"));

        List<SongResponse> songs = songService.listSongsByAlbum(albumId);

        return new AlbumDetailResponse(
                album.getId(),
                album.getTitle(),
                album.getArtist().getId(),
                album.getArtist().getName(),
                songs
        );
    }

    private AlbumResponse toAlbumResponse(Album album) {
        return new AlbumResponse(
                album.getId(),
                album.getTitle(),
                album.getArtist().getId(),
                album.getArtist().getName()
        );
    }
}

