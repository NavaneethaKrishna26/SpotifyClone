import { apiFetch } from './api.js';
import { setToken, clearToken } from './token.js';

export async function registerUser({ name, email, password }) {
  const data = await apiFetch('/api/auth/register', {
    method: 'POST',
    body: JSON.stringify({ name, email, password })
  });

  // Save JWT so user is logged in after registration.
  setToken(data.token);
  return data;
}

export async function loginUser({ email, password }) {
  const data = await apiFetch('/api/auth/login', {
    method: 'POST',
    body: JSON.stringify({ email, password })
  });

  setToken(data.token);
  return data;
}

export function logoutUser() {
  // JWT localStorage logout (no backend call needed in this simple project).
  clearToken();
}

