package com.example.spotifyclone.controller;

import com.example.spotifyclone.dto.music.AlbumDetailResponse;
import com.example.spotifyclone.dto.music.AlbumResponse;
import com.example.spotifyclone.service.AlbumService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Public albums endpoints.
 */
@RestController
@RequestMapping("/api/albums")
public class AlbumController {

    private final AlbumService albumService;

    public AlbumController(AlbumService albumService) {
        this.albumService = albumService;
    }

    /**
     * List albums (optional search): /api/albums?search=best
     */
    @GetMapping
    public ResponseEntity<List<AlbumResponse>> list(@RequestParam(value = "search", required = false) String search) {
        return ResponseEntity.ok(albumService.listAlbums(search));
    }

    /**
     * Get album details including songs.
     */
    @GetMapping("/{albumId}")
    public ResponseEntity<AlbumDetailResponse> details(@PathVariable Long albumId) {
        return ResponseEntity.ok(albumService.getAlbumDetails(albumId));
    }
}

