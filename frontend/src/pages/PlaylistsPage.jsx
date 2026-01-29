import { useEffect, useState } from 'react';
import { Link } from 'react-router-dom';
import { createPlaylist, deletePlaylist, listPlaylists, renamePlaylist } from '../services/playlistService.js';

export default function PlaylistsPage() {
  const [playlists, setPlaylists] = useState([]);
  const [newName, setNewName] = useState('');

  const [error, setError] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    load();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  async function load() {
    setError('');
    try {
      const data = await listPlaylists();
      setPlaylists(data);
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleCreate() {
    if (!newName.trim()) return;

    setLoading(true);
    setError('');
    try {
      await createPlaylist(newName.trim());
      setNewName('');
      await load();
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  async function handleRename(playlistId, name) {
    const trimmed = name.trim();
    if (!trimmed) return;
    setError('');
    try {
      await renamePlaylist(playlistId, trimmed);
      await load();
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleDelete(playlistId) {
    const ok = window.confirm('Delete this playlist?');
    if (!ok) return;

    setError('');
    try {
      await deletePlaylist(playlistId);
      await load();
    } catch (err) {
      setError(err.message);
    }
  }

  return (
    <div className="card">
      <h2 className="title">My Playlists</h2>
      <p className="muted">Create, rename, delete, and open playlists.</p>

      {error ? <div className="errorBox">{error}</div> : null}

      <div className="row" style={{ marginTop: 12 }}>
        <input value={newName} onChange={(e) => setNewName(e.target.value)} placeholder="New playlist name" />
        <button className="primary" onClick={handleCreate} disabled={loading}>
          {loading ? 'Creating...' : 'Create'}
        </button>
      </div>

      <div style={{ marginTop: 16 }}>
        {playlists.length === 0 ? (
          <div className="muted">No playlists yet. Create your first one above.</div>
        ) : (
          playlists.map((p) => (
            <PlaylistRow key={p.id} playlist={p} onRename={handleRename} onDelete={handleDelete} />
          ))
        )}
      </div>
    </div>
  );
}

function PlaylistRow({ playlist, onRename, onDelete }) {
  const [editingName, setEditingName] = useState(playlist.name);
  const [isEditing, setIsEditing] = useState(false);

  function startEdit() {
    setIsEditing(true);
    setEditingName(playlist.name);
  }

  async function save() {
    await onRename(playlist.id, editingName);
    setIsEditing(false);
  }

  return (
    <div className="listItem">
      <div>
        {!isEditing ? (
          <>
            <div>{playlist.name}</div>
            <div className="muted">ID: {playlist.id}</div>
          </>
        ) : (
          <div className="row">
            <input value={editingName} onChange={(e) => setEditingName(e.target.value)} />
            <button className="primary" onClick={save}>
              Save
            </button>
            <button onClick={() => setIsEditing(false)}>Cancel</button>
          </div>
        )}
      </div>

      <div className="row">
        <Link to={`/playlists/${playlist.id}`}>
          <button>Open</button>
        </Link>
        {!isEditing ? <button onClick={startEdit}>Rename</button> : null}
        <button className="danger" onClick={() => onDelete(playlist.id)}>
          Delete
        </button>
      </div>
    </div>
  );
}

