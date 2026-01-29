package com.example.spotifyclone.controller;

import com.example.spotifyclone.dto.music.ArtistResponse;
import com.example.spotifyclone.service.ArtistService;
import com.example.spotifyclone.util.SecurityUtils;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * Artists endpoints:
 * - list/search (public)
 * - follow/unfollow (protected)
 * - view followed artists (protected)
 */
@RestController
@RequestMapping("/api/artists")
public class ArtistController {

    private final ArtistService artistService;

    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;
    }

    /**
     * List/search artists.
     * Optional search: /api/artists?search=ed
     *
     * If user is logged-in (token provided), each artist includes "followed" boolean.
     */
    @GetMapping
    public ResponseEntity<List<ArtistResponse>> list(@RequestParam(value = "search", required = false) String search) {
        String emailOrNull = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(artistService.listArtists(search, emailOrNull));
    }

    /**
     * View followed artists (protected).
     */
    @GetMapping("/followed")
    public ResponseEntity<List<ArtistResponse>> followed() {
        String email = SecurityUtils.getCurrentUserEmail();
        return ResponseEntity.ok(artistService.listFollowedArtists(email));
    }

    @PostMapping("/{artistId}/follow")
    public ResponseEntity<Void> follow(@PathVariable Long artistId) {
        String email = SecurityUtils.getCurrentUserEmail();
        artistService.followArtist(artistId, email);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/{artistId}/follow")
    public ResponseEntity<Void> unfollow(@PathVariable Long artistId) {
        String email = SecurityUtils.getCurrentUserEmail();
        artistService.unfollowArtist(artistId, email);
        return ResponseEntity.ok().build();
    }
}

