package com.example.spotifyclone.controller;

import com.example.spotifyclone.dto.playlist.CreatePlaylistRequest;
import com.example.spotifyclone.dto.playlist.PlaylistDetailResponse;
import com.example.spotifyclone.dto.playlist.PlaylistResponse;
import com.example.spotifyclone.dto.playlist.RenamePlaylistRequest;
import com.example.spotifyclone.service.PlaylistService;
import com.example.spotifyclone.util.SecurityUtils;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Playlists endpoints (all protected).
 */
@RestController
@RequestMapping("/api/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;

    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @GetMapping
    public ResponseEntity<List<PlaylistResponse>> listMyPlaylists() {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(playlistService.listMyPlaylists(email));
    }

    @PostMapping
    public ResponseEntity<PlaylistResponse> create(@Valid @RequestBody CreatePlaylistRequest request) {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(playlistService.createPlaylist(email, request.getName()));
    }

    @PutMapping("/{playlistId}")
    public ResponseEntity<PlaylistResponse> rename(
            @PathVariable Long playlistId,
            @Valid @RequestBody RenamePlaylistRequest request
    ) {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(playlistService.renamePlaylist(email, playlistId, request.getName()));
    }

    @DeleteMapping("/{playlistId}")
    public ResponseEntity<Void> delete(@PathVariable Long playlistId) {
        String email = SecurityUtils.getCurrentUserEmail();
        playlistService.deletePlaylist(email, playlistId);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{playlistId}")
    public ResponseEntity<PlaylistDetailResponse> details(@PathVariable Long playlistId) {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(playlistService.getPlaylistDetails(email, playlistId));
    }

    @PostMapping("/{playlistId}/songs/{songId}")
    public ResponseEntity<Void> addSong(@PathVariable Long playlistId, @PathVariable Long songId) {
        String email = SecurityUtils.getCurrentUserEmail();
        playlistService.addSongToPlaylist(email, playlistId, songId);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{playlistId}/songs/{songId}")
    public ResponseEntity<Void> removeSong(@PathVariable Long playlistId, @PathVariable Long songId) {
        String email = SecurityUtils.getCurrentUserEmail();
        playlistService.removeSongFromPlaylist(email, playlistId, songId);
        return ResponseEntity.ok().build();
    }
}

