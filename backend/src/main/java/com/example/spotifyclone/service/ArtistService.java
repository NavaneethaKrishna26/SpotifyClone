package com.example.spotifyclone.service;

import com.example.spotifyclone.dto.music.ArtistResponse;
import com.example.spotifyclone.entity.Artist;
import com.example.spotifyclone.entity.User;
import com.example.spotifyclone.exception.NotFoundException;
import com.example.spotifyclone.repository.ArtistRepository;
import com.example.spotifyclone.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Artist business logic, including follow/unfollow.
 */
@Service
public class ArtistService {

    private final ArtistRepository artistRepository;
    private final UserService userService;
    private final UserRepository userRepository;

    public ArtistService(ArtistRepository artistRepository, UserService userService, UserRepository userRepository) {
        this.artistRepository = artistRepository;
        this.userService = userService;
        this.userRepository = userRepository;
    }

    public List<ArtistResponse> listArtists(String search, String currentUserEmailOrNull) {
        List<Artist> artists;

        if (search == null || search.trim().isEmpty()) {
            artists = artistRepository.findAll();
        } else {
            artists = artistRepository.findByNameContainingIgnoreCase(search.trim());
        }

        // If user is logged in, we compute which artists are followed.
        Set<Long> followedIds = new HashSet<>();
        if (currentUserEmailOrNull != null) {
            User user = userService.getUserByEmailOrThrow(currentUserEmailOrNull);
            for (Artist a : user.getFollowedArtists()) {
                followedIds.add(a.getId());
            }
        }

        Set<Long> finalFollowedIds = followedIds;
        return artists.stream()
                .map(a -> new ArtistResponse(a.getId(), a.getName(), finalFollowedIds.contains(a.getId())))
                .toList();
    }

    public List<ArtistResponse> listFollowedArtists(String currentUserEmail) {
        User user = userService.getUserByEmailOrThrow(currentUserEmail);
        return user.getFollowedArtists().stream()
                .map(a -> new ArtistResponse(a.getId(), a.getName(), true))
                .toList();
    }

    public void followArtist(Long artistId, String currentUserEmail) {
        User user = userService.getUserByEmailOrThrow(currentUserEmail);
        Artist artist = artistRepository.findById(artistId)
                .orElseThrow(() -> new NotFoundException("Artist not found"));

        // Avoid duplicates (simple id check).
        boolean alreadyFollowed = user.getFollowedArtists().stream().anyMatch(a -> a.getId().equals(artistId));
        if (!alreadyFollowed) {
            user.getFollowedArtists().add(artist);
        }
        // Saving user updates the join table (user_followed_artists)
        userRepository.save(user);
    }

    public void unfollowArtist(Long artistId, String currentUserEmail) {
        User user = userService.getUserByEmailOrThrow(currentUserEmail);

        // Remove by id (safer than relying on object equality/proxies).
        user.getFollowedArtists().removeIf(a -> a.getId().equals(artistId));
        userRepository.save(user);
    }
}

