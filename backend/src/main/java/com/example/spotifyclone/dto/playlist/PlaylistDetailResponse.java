package com.example.spotifyclone.dto.playlist;

import com.example.spotifyclone.dto.music.SongResponse;

import java.util.List;

/**
 * Playlist detail response: playlist + songs.
 */
public class PlaylistDetailResponse {

    private Long id;
    private String name;
    private List<SongResponse> songs;

    public PlaylistDetailResponse() {
    }

    public PlaylistDetailResponse(Long id, String name, List<SongResponse> songs) {
        this.id = id;
        this.name = name;
        this.songs = songs;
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

    public List<SongResponse> getSongs() {
        return songs;
    }

    public void setSongs(List<SongResponse> songs) {
        this.songs = songs;
    }
}

