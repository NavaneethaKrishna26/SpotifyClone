package com.example.spotifyclone.controller;

import com.example.spotifyclone.dto.music.SongResponse;
import com.example.spotifyclone.service.SongService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Public songs endpoints.
 */
@RestController
@RequestMapping("/api/songs")
public class SongController {

    private final SongService songService;

    public SongController(SongService songService) {
        this.songService = songService;
    }

    /**
     * List all songs.
     * Optional search: /api/songs?search=love
     */
    @GetMapping
    public ResponseEntity<List<SongResponse>> list(@RequestParam(value = "search", required = false) String search) {
        return ResponseEntity.ok(songService.listSongs(search));
    }
}

