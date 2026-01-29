import { apiFetch } from './api.js';

export function getMyProfile() {
  return apiFetch('/api/users/me');
}

export function updateMyProfile({ name, email }) {
  return apiFetch('/api/users/me', {
    method: 'PUT',
    body: JSON.stringify({ name, email })
  });
}

