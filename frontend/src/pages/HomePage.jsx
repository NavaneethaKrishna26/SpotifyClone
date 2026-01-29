import { useEffect, useMemo, useState } from 'react';
import AudioPlayer from '../components/AudioPlayer.jsx';
import SongList from '../components/SongList.jsx';
import ArtistList from '../components/ArtistList.jsx';
import AlbumList from '../components/AlbumList.jsx';

import { getSongs } from '../services/songService.js';
import { getArtists, followArtist, unfollowArtist } from '../services/artistService.js';
import { getAlbums, getAlbumDetails } from '../services/albumService.js';

export default function HomePage() {
  const [activeTab, setActiveTab] = useState('songs'); // songs | artists | albums

  const [songs, setSongs] = useState([]);
  const [artists, setArtists] = useState([]);
  const [albums, setAlbums] = useState([]);

  const [songSearch, setSongSearch] = useState('');
  const [artistSearch, setArtistSearch] = useState('');
  const [albumSearch, setAlbumSearch] = useState('');

  const [currentSong, setCurrentSong] = useState(null);
  const [albumSongs, setAlbumSongs] = useState(null); // { albumTitle, songs }

  const [error, setError] = useState('');

  // Load initial data
  useEffect(() => {
    loadSongs('');
    loadArtists('');
    loadAlbums('');
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  async function loadSongs(searchText) {
    setError('');
    try {
      const data = await getSongs(searchText);
      setSongs(data);
    } catch (err) {
      setError(err.message);
    }
  }

  async function loadArtists(searchText) {
    setError('');
    try {
      const data = await getArtists(searchText);
      setArtists(data);
    } catch (err) {
      setError(err.message);
    }
  }

  async function loadAlbums(searchText) {
    setError('');
    try {
      const data = await getAlbums(searchText);
      setAlbums(data);
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleOpenAlbum(albumId) {
    setError('');
    try {
      const details = await getAlbumDetails(albumId);
      setAlbumSongs({
        albumTitle: details.title,
        artistName: details.artistName,
        songs: details.songs
      });
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleFollow(artistId) {
    setError('');
    try {
      await followArtist(artistId);
      // Reload artists to refresh followed state
      await loadArtists(artistSearch);
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleUnfollow(artistId) {
    setError('');
    try {
      await unfollowArtist(artistId);
      await loadArtists(artistSearch);
    } catch (err) {
      setError(err.message);
    }
  }

  const tabButtonClass = useMemo(() => {
    return (tab) => (tab === activeTab ? 'primary' : '');
  }, [activeTab]);

  return (
    <div className="stack">
      <div className="card">
        <h2 className="title">Home</h2>
        <p className="muted">
          Browse songs, artists, and albums. Click Play to start listening using the HTML5 audio player.
        </p>

        {error ? <div className="errorBox">{error}</div> : null}

        <div className="row" style={{ marginTop: 12 }}>
          <button className={tabButtonClass('songs')} onClick={() => setActiveTab('songs')}>
            Songs
          </button>
          <button className={tabButtonClass('artists')} onClick={() => setActiveTab('artists')}>
            Artists
          </button>
          <button className={tabButtonClass('albums')} onClick={() => setActiveTab('albums')}>
            Albums
          </button>
        </div>
      </div>

      {/* Tabs */}
      <div className="grid3">
        <div className="card">
          {activeTab === 'songs' ? (
            <>
              <h3 className="title">Songs</h3>
              <div className="row">
                <input
                  value={songSearch}
                  onChange={(e) => setSongSearch(e.target.value)}
                  placeholder="Search songs by name"
                />
                <button onClick={() => loadSongs(songSearch)}>Search</button>
                <button onClick={() => (setSongSearch(''), loadSongs(''))}>Clear</button>
              </div>

              <div style={{ marginTop: 10 }}>
                <SongList songs={songs} onPlay={(song) => setCurrentSong(song)} />
              </div>
            </>
          ) : null}

          {activeTab === 'artists' ? (
            <>
              <h3 className="title">Artists</h3>
              <div className="row">
                <input
                  value={artistSearch}
                  onChange={(e) => setArtistSearch(e.target.value)}
                  placeholder="Search artists by name"
                />
                <button onClick={() => loadArtists(artistSearch)}>Search</button>
                <button onClick={() => (setArtistSearch(''), loadArtists(''))}>Clear</button>
              </div>

              <div style={{ marginTop: 10 }}>
                <ArtistList artists={artists} onFollow={handleFollow} onUnfollow={handleUnfollow} />
              </div>
            </>
          ) : null}

          {activeTab === 'albums' ? (
            <>
              <h3 className="title">Albums</h3>
              <div className="row">
                <input
                  value={albumSearch}
                  onChange={(e) => setAlbumSearch(e.target.value)}
                  placeholder="Search albums by title"
                />
                <button onClick={() => loadAlbums(albumSearch)}>Search</button>
                <button onClick={() => (setAlbumSearch(''), loadAlbums(''), setAlbumSongs(null))}>Clear</button>
              </div>

              <div style={{ marginTop: 10 }}>
                <AlbumList albums={albums} onOpenAlbum={handleOpenAlbum} />
              </div>
            </>
          ) : null}
        </div>

        <div className="card">
          <h3 className="title">Album Songs</h3>
          {!albumSongs ? (
            <div className="muted">Pick an album and click “View songs”.</div>
          ) : (
            <>
              <div className="row" style={{ justifyContent: 'space-between' }}>
                <div>
                  <div>{albumSongs.albumTitle}</div>
                  <div className="muted">{albumSongs.artistName}</div>
                </div>
                <button onClick={() => setAlbumSongs(null)}>Close</button>
              </div>

              <div style={{ marginTop: 10 }}>
                <SongList songs={albumSongs.songs} onPlay={(song) => setCurrentSong(song)} />
              </div>
            </>
          )}
        </div>

        <div>
          <AudioPlayer currentSong={currentSong} />
        </div>
      </div>
    </div>
  );
}

