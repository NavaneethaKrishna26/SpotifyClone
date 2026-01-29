import { apiFetch } from './api.js';

export function getSongs(searchText = '') {
  const query = searchText ? `?search=${encodeURIComponent(searchText)}` : '';
  return apiFetch(`/api/songs${query}`);
}

