import { Navigate } from 'react-router-dom';
import { isLoggedIn } from '../services/token.js';

/**
 * Very simple protected routing:
 * - If token exists -> allow
 * - Else -> redirect to /login
 */
export default function ProtectedRoute({ children }) {
  if (!isLoggedIn()) {
    return <Navigate to="/login" replace />;
  }
  return children;
}

