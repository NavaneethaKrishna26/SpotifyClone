import { useEffect, useState } from 'react';
import { Link, useParams } from 'react-router-dom';
import SongList from '../components/SongList.jsx';
import { getSongs } from '../services/songService.js';
import { addSongToPlaylist, getPlaylistDetails, removeSongFromPlaylist } from '../services/playlistService.js';

export default function PlaylistDetailPage() {
  const { playlistId } = useParams();

  const [playlist, setPlaylist] = useState(null);
  const [allSongs, setAllSongs] = useState([]);
  const [songSearch, setSongSearch] = useState('');

  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    loadAll('');
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [playlistId]);

  async function loadAll(searchText) {
    setError('');
    try {
      const [pl, songs] = await Promise.all([getPlaylistDetails(playlistId), getSongs(searchText)]);
      setPlaylist(pl);
      setAllSongs(songs);
    } catch (err) {
      setError(err.message);
    }
  }

  async function refreshPlaylistOnly() {
    const pl = await getPlaylistDetails(playlistId);
    setPlaylist(pl);
  }

  async function handleAddSong(songId) {
    setError('');
    setLoading(true);
    try {
      await addSongToPlaylist(playlistId, songId);
      await refreshPlaylistOnly();
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function handleRemoveSong(songId) {
    setError('');
    setLoading(true);
    try {
      await removeSongFromPlaylist(playlistId, songId);
      await refreshPlaylistOnly();
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="stack">
      <div className="card">
        <div className="row" style={{ justifyContent: 'space-between' }}>
          <div>
            <h2 className="title">Playlist Details</h2>
            <div className="muted">Add/remove songs inside this playlist.</div>
          </div>
          <Link to="/playlists">
            <button>Back</button>
          </Link>
        </div>

        {error ? <div className="errorBox">{error}</div> : null}
      </div>

      {!playlist ? (
        <div className="card muted">Loading...</div>
      ) : (
        <div className="grid3">
          <div className="card">
            <h3 className="title">{playlist.name}</h3>
            <div className="muted">Playlist ID: {playlist.id}</div>

            <div style={{ marginTop: 10 }}>
              {playlist.songs.length === 0 ? (
                <div className="muted">No songs in this playlist yet.</div>
              ) : (
                <>
                  <div className="muted" style={{ marginBottom: 6 }}>
                    Songs in playlist
                  </div>
                  <SongList
                    songs={playlist.songs}
                    onPlay={() => {}}
                    rightSlot={(song) => (
                      <button className="danger" onClick={() => handleRemoveSong(song.id)} disabled={loading}>
                        Remove
                      </button>
                    )}
                  />
                </>
              )}
            </div>
          </div>

          <div className="card" style={{ gridColumn: 'span 2' }}>
            <h3 className="title">Add Songs</h3>
            <div className="row">
              <input
                value={songSearch}
                onChange={(e) => setSongSearch(e.target.value)}
                placeholder="Search songs by name"
              />
              <button onClick={() => loadAll(songSearch)}>Search</button>
              <button onClick={() => (setSongSearch(''), loadAll(''))}>Clear</button>
            </div>

            <div style={{ marginTop: 10 }}>
              <SongList
                songs={allSongs}
                onPlay={() => {}}
                rightSlot={(song) => (
                  <button className="primary" onClick={() => handleAddSong(song.id)} disabled={loading}>
                    Add
                  </button>
                )}
              />
            </div>
          </div>
        </div>
      )}
    </div>
  );
}

