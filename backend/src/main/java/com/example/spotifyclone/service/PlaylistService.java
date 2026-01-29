package com.example.spotifyclone.service;

import com.example.spotifyclone.dto.music.SongResponse;
import com.example.spotifyclone.dto.playlist.PlaylistDetailResponse;
import com.example.spotifyclone.dto.playlist.PlaylistResponse;
import com.example.spotifyclone.entity.Playlist;
import com.example.spotifyclone.entity.PlaylistSong;
import com.example.spotifyclone.entity.Song;
import com.example.spotifyclone.entity.User;
import com.example.spotifyclone.exception.BadRequestException;
import com.example.spotifyclone.exception.NotFoundException;
import com.example.spotifyclone.repository.PlaylistRepository;
import com.example.spotifyclone.repository.PlaylistSongRepository;
import com.example.spotifyclone.repository.SongRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

/**
 * Playlist business logic.
 *
 * IMPORTANT: Every playlist operation is tied to the current logged-in user.
 * This prevents users from modifying someone else's playlists.
 */
@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final PlaylistSongRepository playlistSongRepository;
    private final SongRepository songRepository;
    private final UserService userService;
    private final SongService songService;

    public PlaylistService(
            PlaylistRepository playlistRepository,
            PlaylistSongRepository playlistSongRepository,
            SongRepository songRepository,
            UserService userService,
            SongService songService
    ) {
        this.playlistRepository = playlistRepository;
        this.playlistSongRepository = playlistSongRepository;
        this.songRepository = songRepository;
        this.userService = userService;
        this.songService = songService;
    }

    public List<PlaylistResponse> listMyPlaylists(String ownerEmail) {
        return playlistRepository.findByOwnerEmail(ownerEmail)
                .stream()
                .map(p -> new PlaylistResponse(p.getId(), p.getName()))
                .toList();
    }

    public PlaylistResponse createPlaylist(String ownerEmail, String name) {
        User owner = userService.getUserByEmailOrThrow(ownerEmail);
        Playlist playlist = new Playlist(name.trim(), owner);
        Playlist saved = playlistRepository.save(playlist);
        return new PlaylistResponse(saved.getId(), saved.getName());
    }

    public PlaylistResponse renamePlaylist(String ownerEmail, Long playlistId, String newName) {
        Playlist playlist = playlistRepository.findByIdAndOwnerEmail(playlistId, ownerEmail)
                .orElseThrow(() -> new NotFoundException("Playlist not found"));

        playlist.setName(newName.trim());
        Playlist saved = playlistRepository.save(playlist);
        return new PlaylistResponse(saved.getId(), saved.getName());
    }
    @Transactional
    public void deletePlaylist(String ownerEmail, Long playlistId) {
        Playlist playlist = playlistRepository.findByIdAndOwnerEmail(playlistId, ownerEmail)
                .orElseThrow(() -> new NotFoundException("Playlist not found"));

        // delete join rows first (simple, avoids foreign key issues)
        playlistSongRepository.deleteByPlaylistId(playlist.getId());
        playlistRepository.delete(playlist);
    }

    public PlaylistDetailResponse getPlaylistDetails(String ownerEmail, Long playlistId) {
        Playlist playlist = playlistRepository.findByIdAndOwnerEmail(playlistId, ownerEmail)
                .orElseThrow(() -> new NotFoundException("Playlist not found"));

        List<SongResponse> songs = playlistSongRepository.findByPlaylistIdOrderByAddedAtDesc(playlistId)
                .stream()
                .map(PlaylistSong::getSong)
                .map(songService::toSongResponse)
                .toList();

        return new PlaylistDetailResponse(playlist.getId(), playlist.getName(), songs);
    }

    public void addSongToPlaylist(String ownerEmail, Long playlistId, Long songId) {
        Playlist playlist = playlistRepository.findByIdAndOwnerEmail(playlistId, ownerEmail)
                .orElseThrow(() -> new NotFoundException("Playlist not found"));

        Song song = songRepository.findById(songId)
                .orElseThrow(() -> new NotFoundException("Song not found"));

        if (playlistSongRepository.existsByPlaylistIdAndSongId(playlistId, songId)) {
            throw new BadRequestException("Song already exists in this playlist");
        }

        PlaylistSong playlistSong = new PlaylistSong(playlist, song, Instant.now());
        playlistSongRepository.save(playlistSong);
    }

    public void removeSongFromPlaylist(String ownerEmail, Long playlistId, Long songId) {
        playlistRepository.findByIdAndOwnerEmail(playlistId, ownerEmail)
                .orElseThrow(() -> new NotFoundException("Playlist not found"));

        playlistSongRepository.deleteByPlaylistIdAndSongId(playlistId, songId);
    }
}

