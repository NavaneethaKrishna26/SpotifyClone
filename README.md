# Spotify-like Music Streaming App (Beginner-Friendly)

This is a **complete, runnable** Spotify-like demo app built with:
- **Frontend**: React (Vite) + plain CSS + `fetch()` + JWT in `localStorage`
- **Backend**: Spring Boot + Spring Security (JWT) + MySQL + JPA/Hibernate + BCrypt

It includes **all required features**:
- Authentication: Register, Login, JWT generation/validation, Logout (clear token)
- User: View profile, Update profile
- Songs: List, Search, Play (HTML5 audio)
- Artists: List, Search, Follow, Unfollow, View followed artists
- Albums: List, Search, View album songs
- Playlists: Create, Rename, Delete, Add/Remove songs, View playlist

---

## SECTION 1: Project Overview

### How it works (high level)
- Frontend calls backend REST APIs using `fetch()`
- Backend returns JSON
- After login/register, backend returns a **JWT token**
- Frontend stores JWT in `localStorage`
- For protected APIs, frontend sends: `Authorization: Bearer <token>`
- Backend `JwtAuthFilter` validates token and sets the logged-in user in Spring Security context

---

## SECTION 2: Frontend Folder Structure

```
frontend/
  index.html
  package.json
  vite.config.js
  src/
    main.jsx
    App.jsx
    components/
      AlbumList.jsx
      ArtistList.jsx
      AudioPlayer.jsx
      AudioPlayer.css
      Navbar.jsx
      Navbar.css
      ProtectedRoute.jsx
      SongList.jsx
    pages/
      HomePage.jsx
      LoginPage.jsx
      PlaylistDetailPage.jsx
      PlaylistsPage.jsx
      ProfilePage.jsx
      RegisterPage.jsx
    services/
      api.js
      albumService.js
      artistService.js
      authService.js
      config.js
      playlistService.js
      songService.js
      token.js
    styles/
      global.css
```

---

## SECTION 3: Frontend Code (file-by-file)

All frontend code is inside the `frontend/` folder in this workspace.

---

## SECTION 4: Backend Folder Structure

```
backend/
  pom.xml
  src/
    main/
      resources/
        application.properties
      java/
        com/example/spotifyclone/
          SpotifyCloneApplication.java
          config/
            SecurityConfig.java
          controller/
            AlbumController.java
            ArtistController.java
            AuthController.java
            PlaylistController.java
            SongController.java
            UserController.java
          dto/
            auth/
              AuthResponse.java
              LoginRequest.java
              RegisterRequest.java
            music/
              AlbumDetailResponse.java
              AlbumResponse.java
              ArtistResponse.java
              SongResponse.java
            playlist/
              CreatePlaylistRequest.java
              PlaylistDetailResponse.java
              PlaylistResponse.java
              RenamePlaylistRequest.java
            user/
              UpdateProfileRequest.java
              UserProfileResponse.java
          entity/
            Album.java
            Artist.java
            Playlist.java
            PlaylistSong.java
            Song.java
            User.java
          exception/
            ApiErrorResponse.java
            ApiExceptionHandler.java
            BadRequestException.java
            NotFoundException.java
          repository/
            AlbumRepository.java
            ArtistRepository.java
            PlaylistRepository.java
            PlaylistSongRepository.java
            SongRepository.java
            UserRepository.java
          security/
            CustomUserDetailsService.java
            JwtAuthFilter.java
            JwtService.java
          seed/
            DataSeeder.java
          util/
            SecurityUtils.java
```

---

## SECTION 5: Backend Code (file-by-file)

All backend code is inside the `backend/` folder in this workspace.

---

## SECTION 6: Database Schema (tables explanation)

This project uses **JPA/Hibernate** with:
```
spring.jpa.hibernate.ddl-auto=update
```
So tables are created automatically from entities.

### Tables (what they represent)
- **users**
  - `id` (PK)
  - `name`
  - `email` (unique)
  - `password_hash`
- **artists**
  - `id` (PK)
  - `name`
- **albums**
  - `id` (PK)
  - `title`
  - `artist_id` (FK → artists.id)
- **songs**
  - `id` (PK)
  - `title`
  - `audio_url`
  - `duration_seconds` (nullable)
  - `artist_id` (FK → artists.id)
  - `album_id` (nullable FK → albums.id)
- **playlists**
  - `id` (PK)
  - `name`
  - `owner_user_id` (FK → users.id)
- **playlist_songs** (join table)
  - `id` (PK)
  - `playlist_id` (FK → playlists.id)
  - `song_id` (FK → songs.id)
  - `added_at`
  - Unique constraint: `(playlist_id, song_id)` (no duplicates)
- **user_followed_artists** (join table)
  - `user_id` (FK → users.id)
  - `artist_id` (FK → artists.id)

---

## Sample JSON Request/Response

### Register
`POST /api/auth/register`

Request:
```json
{
  "name": "Navaneetha",
  "email": "nav@example.com",
  "password": "secret123"
}
```

Response:
```json
{
  "token": "JWT_TOKEN_HERE",
  "userId": 1,
  "name": "Navaneetha",
  "email": "nav@example.com"
}
```

### Login
`POST /api/auth/login`

Request:
```json
{
  "email": "nav@example.com",
  "password": "secret123"
}
```

Response is same shape as register.

### List songs (public)
`GET /api/songs?search=track`

Response:
```json
[
  {
    "id": 1,
    "title": "SoundHelix Track 1",
    "audioUrl": "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3",
    "durationSeconds": null,
    "artistId": 1,
    "artistName": "SoundHelix",
    "albumId": 1,
    "albumTitle": "Demo Album 1"
  }
]
```

### Follow an artist (protected)
`POST /api/artists/1/follow`

Header:
```
Authorization: Bearer YOUR_TOKEN
```

Response: `200 OK` (no body)

### Create playlist (protected)
`POST /api/playlists`

Request:
```json
{
  "name": "My Favorites"
}
```

Response:
```json
{
  "id": 1,
  "name": "My Favorites"
}
```

---

## SECTION 7: How to Run Frontend

### 1) Install Node.js
Install Node.js LTS (so `npm` works).

### 2) Install dependencies
Open terminal in the `frontend/` folder:
```bash
npm install
```

### 3) Run dev server
```bash
npm run dev
```

Frontend runs at: `http://localhost:5173`

---

## SECTION 8: How to Run Backend

### 1) Install Java + MySQL
- Java **17**
- MySQL **8**

### 2) Create database
In MySQL:
```sql
CREATE DATABASE spotify_clone_db;
```

### 3) Configure MySQL username/password
Edit:
- `backend/src/main/resources/application.properties`

Update:
- `spring.datasource.username`
- `spring.datasource.password`

### 4) Run Spring Boot
Open terminal in the `backend/` folder:
```bash
mvn spring-boot:run
```

Backend runs at: `http://localhost:8080`

### 5) Test quickly
- Open frontend: `http://localhost:5173`
- Register a new user
- Go to Playlists and create a playlist
- Use Home to play songs (seeded automatically)

