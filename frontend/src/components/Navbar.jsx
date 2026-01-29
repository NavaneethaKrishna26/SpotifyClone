import { Link, useNavigate } from "react-router-dom";
import { isLoggedIn } from "../services/token.js";
import { logoutUser } from "../services/authService.js";
import "./Navbar.css";

export default function Navbar() {
  const navigate = useNavigate();
  const loggedIn = isLoggedIn();

  function handleLogout() {
    logoutUser();
    navigate("/login");
  }

  return (
    <div className="navBar">
      <div className="navInner">
        <div className="inner1">
          <Link to="/" className="brand">
            SpotifyClone
          </Link>
        </div>
        <div className="inner2">
          <div className="navLinks">
            <Link to="/">Home</Link>
            {loggedIn && <Link to="/playlists">Playlists</Link>}
            {loggedIn && <Link to="/profile">Profile</Link>}
          </div>

          <div className="navActions">
            {!loggedIn ? (
              <div className="row">
                <Link to="/login" className="navButton">
                  Login
                </Link>
                <Link to="/register" className="navButton navButtonPrimary">
                  Register
                </Link>
              </div>
            ) : (
              <button
                className="navButton navButtonDanger"
                onClick={handleLogout}
              >
                Logout
              </button>
            )}
          </div>
        </div>
      </div>
    </div>
  );
}
