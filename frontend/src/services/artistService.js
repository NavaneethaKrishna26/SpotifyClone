import { apiFetch } from './api.js';

export function getArtists(searchText = '') {
  const query = searchText ? `?search=${encodeURIComponent(searchText)}` : '';
  return apiFetch(`/api/artists${query}`);
}

export function getFollowedArtists() {
  return apiFetch('/api/artists/followed');
}

export function followArtist(artistId) {
  return apiFetch(`/api/artists/${artistId}/follow`, { method: 'POST' });
}

export function unfollowArtist(artistId) {
  return apiFetch(`/api/artists/${artistId}/follow`, { method: 'DELETE' });
}

