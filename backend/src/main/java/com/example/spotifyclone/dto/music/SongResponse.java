package com.example.spotifyclone.dto.music;

/**
 * Song response used by many endpoints.
 *
 * We flatten related info (artist name, album title) to keep frontend simple.
 */
public class SongResponse {

    private Long id;
    private String title;
    private String audioUrl;
    private Integer durationSeconds;

    private Long artistId;
    private String artistName;

    private Long albumId;      // can be null
    private String albumTitle; // can be null

    public SongResponse() {
    }

    public SongResponse(
            Long id,
            String title,
            String audioUrl,
            Integer durationSeconds,
            Long artistId,
            String artistName,
            Long albumId,
            String albumTitle
    ) {
        this.id = id;
        this.title = title;
        this.audioUrl = audioUrl;
        this.durationSeconds = durationSeconds;
        this.artistId = artistId;
        this.artistName = artistName;
        this.albumId = albumId;
        this.albumTitle = albumTitle;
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

    public String getAudioUrl() {
        return audioUrl;
    }

    public void setAudioUrl(String audioUrl) {
        this.audioUrl = audioUrl;
    }

    public Integer getDurationSeconds() {
        return durationSeconds;
    }

    public void setDurationSeconds(Integer durationSeconds) {
        this.durationSeconds = durationSeconds;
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

    public Long getAlbumId() {
        return albumId;
    }

    public void setAlbumId(Long albumId) {
        this.albumId = albumId;
    }

    public String getAlbumTitle() {
        return albumTitle;
    }

    public void setAlbumTitle(String albumTitle) {
        this.albumTitle = albumTitle;
    }
}

