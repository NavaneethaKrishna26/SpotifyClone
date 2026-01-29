/**
 * Reusable list for songs.
 * - Shows title + artist
 * - "Play" button sets the current song in HomePage
 */
export default function SongList({ songs, onPlay, rightSlot }) {
  if (!songs || songs.length === 0) {
    return <div className="muted">No songs found.</div>;
  }

  return (
    <div>
      {songs.map((song) => (
        <div className="listItem" key={song.id}>
          <div>
            <div>{song.title}</div>
            <div className="muted">
              {song.artistName}
              {song.albumTitle ? ` • ${song.albumTitle}` : ''}
            </div>
          </div>

          <div className="row">
            {rightSlot ? rightSlot(song) : null}
            <button className="primary" onClick={() => onPlay(song)}>
              Play
            </button>
          </div>
        </div>
      ))}
    </div>
  );
}

