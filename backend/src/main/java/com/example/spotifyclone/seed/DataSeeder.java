package com.example.spotifyclone.seed;

import com.example.spotifyclone.entity.Album;
import com.example.spotifyclone.entity.Artist;
import com.example.spotifyclone.entity.Song;
import com.example.spotifyclone.repository.AlbumRepository;
import com.example.spotifyclone.repository.ArtistRepository;
import com.example.spotifyclone.repository.SongRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

/**
 * DataSeeder inserts some sample music data on first run.
 *
 * This helps beginners test the UI immediately without manually adding songs.
 */
@Component
public class DataSeeder implements CommandLineRunner {

    private final ArtistRepository artistRepository;
    private final AlbumRepository albumRepository;
    private final SongRepository songRepository;

    public DataSeeder(ArtistRepository artistRepository, AlbumRepository albumRepository, SongRepository songRepository) {
        this.artistRepository = artistRepository;
        this.albumRepository = albumRepository;
        this.songRepository = songRepository;
    }

    @Override
    public void run(String... args) {
        // If we already have songs, we assume DB is seeded.
        if (songRepository.count() > 0) {
            return;
        }

        // Public sample MP3 URLs (simple demo).
        // If a URL stops working in the future, you can replace it in the database.
        String mp3_1 = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3";
        String mp3_2 = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3";
        String mp3_3 = "https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3";

        Artist artist1 = artistRepository.save(new Artist("SoundHelix"));
        Artist artist2 = artistRepository.save(new Artist("Chill Vibes"));
        Artist artist3 = artistRepository.save(new Artist("LoFi Beats"));

        Album album1 = albumRepository.save(new Album("Demo Album 1", artist1));
        Album album2 = albumRepository.save(new Album("Demo Album 2", artist2));

        // Songs
        songRepository.save(new Song("SoundHelix Track 1", mp3_1, null, artist1, album1));
        songRepository.save(new Song("SoundHelix Track 2", mp3_2, null, artist1, album1));
        songRepository.save(new Song("Chill Track 1", mp3_3, null, artist2, album2));

        // Songs without albums (optional)
        songRepository.save(new Song("LoFi Track 1", mp3_2, null, artist3, null));
    }
}

