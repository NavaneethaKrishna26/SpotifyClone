/**
 * Albums list.
 *
 * We keep it simple: clicking "View songs" will show songs inside that album.
 */
export default function AlbumList({ albums, onOpenAlbum }) {
  if (!albums || albums.length === 0) {
    return <div className="muted">No albums found.</div>;
  }

  return (
    <div>
      {albums.map((album) => (
        <div className="listItem" key={album.id}>
          <div>
            <div>{album.title}</div>
            <div className="muted">{album.artistName}</div>
          </div>
          <button onClick={() => onOpenAlbum(album.id)}>View songs</button>
        </div>
      ))}
    </div>
  );
}

