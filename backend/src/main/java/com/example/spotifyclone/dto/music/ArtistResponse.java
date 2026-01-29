package com.example.spotifyclone.dto.music;

/**
 * Artist response.
 *
 * isFollowed helps the UI show Follow/Unfollow button state.
 * If the request is anonymous (no token), isFollowed will be false.
 */
public class ArtistResponse {

    private Long id;
    private String name;
    private boolean followed;

    public ArtistResponse() {
    }

    public ArtistResponse(Long id, String name, boolean followed) {
        this.id = id;
        this.name = name;
        this.followed = followed;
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

    public boolean isFollowed() {
        return followed;
    }

    public void setFollowed(boolean followed) {
        this.followed = followed;
    }
}

