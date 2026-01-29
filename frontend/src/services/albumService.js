import { apiFetch } from './api.js';

export function getAlbums(searchText = '') {
  const query = searchText ? `?search=${encodeURIComponent(searchText)}` : '';
  return apiFetch(`/api/albums${query}`);
}

export function getAlbumDetails(albumId) {
  return apiFetch(`/api/albums/${albumId}`);
}

