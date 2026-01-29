import { apiFetch } from './api.js';

export function listPlaylists() {
  return apiFetch('/api/playlists');
}

export function createPlaylist(name) {
  return apiFetch('/api/playlists', {
    method: 'POST',
    body: JSON.stringify({ name })
  });
}

export function renamePlaylist(playlistId, name) {
  return apiFetch(`/api/playlists/${playlistId}`, {
    method: 'PUT',
    body: JSON.stringify({ name })
  });
}

export function deletePlaylist(playlistId) {
  return apiFetch(`/api/playlists/${playlistId}`, { method: 'DELETE' });
}

export function getPlaylistDetails(playlistId) {
  return apiFetch(`/api/playlists/${playlistId}`);
}

export function addSongToPlaylist(playlistId, songId) {
  return apiFetch(`/api/playlists/${playlistId}/songs/${songId}`, { method: 'POST' });
}

export function removeSongFromPlaylist(playlistId, songId) {
  return apiFetch(`/api/playlists/${playlistId}/songs/${songId}`, { method: 'DELETE' });
}

