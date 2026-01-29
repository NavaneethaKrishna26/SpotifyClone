import { isLoggedIn } from '../services/token.js';

/**
 * Artists list with follow/unfollow buttons.
 */
export default function ArtistList({ artists, onFollow, onUnfollow }) {
  const loggedIn = isLoggedIn();

  if (!artists || artists.length === 0) {
    return <div className="muted">No artists found.</div>;
  }

  return (
    <div>
      {artists.map((artist) => (
        <div className="listItem" key={artist.id}>
          <div>
            <div>{artist.name}</div>
            <div className="muted">{artist.followed ? 'Followed' : 'Not followed'}</div>
          </div>

          <div className="row">
            {!loggedIn ? (
              <span className="pill">Login to follow</span>
            ) : artist.followed ? (
              <button onClick={() => onUnfollow(artist.id)}>Unfollow</button>
            ) : (
              <button className="primary" onClick={() => onFollow(artist.id)}>
                Follow
              </button>
            )}
          </div>
        </div>
      ))}
    </div>
  );
}

