import './AudioPlayer.css';

/**
 * Simple HTML5 audio player wrapper.
 *
 * Parent passes the selected song object:
 * { id, title, audioUrl, artistName, albumTitle }
 */
export default function AudioPlayer({ currentSong }) {
  if (!currentSong) {
    return (
      <div className="card audioCard">
        <div className="muted">Select a song to play.</div>
      </div>
    );
  }

  return (
    <div className="card audioCard">
      <div className="audioTop">
        <div>
          <div className="audioTitle">{currentSong.title}</div>
          <div className="muted">
            {currentSong.artistName}
            {currentSong.albumTitle ? ` • ${currentSong.albumTitle}` : ''}
          </div>
        </div>
        <span className="pill">Now Playing</span>
      </div>

      {/* HTML5 audio player */}
      <audio controls src={currentSong.audioUrl} className="audioElement" />
    </div>
  );
}

