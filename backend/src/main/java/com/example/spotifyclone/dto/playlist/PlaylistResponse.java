package com.example.spotifyclone.dto.playlist;

/**
 * Playlist response for list view.
 */
public class PlaylistResponse {

    private Long id;
    private String name;

    public PlaylistResponse() {
    }

    public PlaylistResponse(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

