import { API_BASE_URL } from './config.js';
import { getToken, clearToken } from './token.js';

/**
 * apiFetch is a small wrapper around fetch().
 *
 * Why we do this:
 * - Avoid repeating base URL + headers everywhere
 * - Automatically attach JWT token (if exists)
 * - Handle 401 globally by clearing token (simple logout)
 */
export async function apiFetch(path, options = {}) {
  const token = getToken();

  const headers = {
    'Content-Type': 'application/json',
    ...(options.headers || {})
  };

  if (token) {
    headers.Authorization = `Bearer ${token}`;
  }

  const response = await fetch(`${API_BASE_URL}${path}`, {
    ...options,
    headers
  });

  // If token is invalid/expired, backend returns 401.
  // We do a simple logout to keep UI consistent.
  if (response.status === 401) {
    clearToken();
    // optional: redirect to login
    window.location.href = '/login';
    throw new Error('Unauthorized. Please login again.');
  }

  // If response has no body (204 or empty), return null.
  const text = await response.text();
  const data = text ? JSON.parse(text) : null;

  if (!response.ok) {
    // Backend sends { message } from ApiExceptionHandler. We show it if present.
    const message = data?.message || `Request failed with status ${response.status}`;
    throw new Error(message);
  }

  return data;
}

