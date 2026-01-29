package com.example.spotifyclone.dto.playlist;

import jakarta.validation.constraints.NotBlank;

public class RenamePlaylistRequest {

    @NotBlank(message = "Playlist name is required")
    private String name;

    public RenamePlaylistRequest() {
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}

