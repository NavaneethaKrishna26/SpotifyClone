package com.example.spotifyclone.dto.music;

import java.util.List;

/**
 * Album details response (album info + songs).
 */
public class AlbumDetailResponse {

    private Long id;
    private String title;
    private Long artistId;
    private String artistName;
    private List<SongResponse> songs;

    public AlbumDetailResponse() {
    }

    public AlbumDetailResponse(Long id, String title, Long artistId, String artistName, List<SongResponse> songs) {
        this.id = id;
        this.title = title;
        this.artistId = artistId;
        this.artistName = artistName;
        this.songs = songs;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Long getArtistId() {
        return artistId;
    }

    public void setArtistId(Long artistId) {
        this.artistId = artistId;
    }

    public String getArtistName() {
        return artistName;
    }

    public void setArtistName(String artistName) {
        this.artistName = artistName;
    }

    public List<SongResponse> getSongs() {
        return songs;
    }

    public void setSongs(List<SongResponse> songs) {
        this.songs = songs;
    }
}

