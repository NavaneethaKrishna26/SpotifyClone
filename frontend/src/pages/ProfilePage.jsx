import { useEffect, useState } from 'react';
import { getMyProfile, updateMyProfile } from '../services/userService.js';

export default function ProfilePage() {
  const [profile, setProfile] = useState(null);
  const [name, setName] = useState('');
  const [email, setEmail] = useState('');

  const [error, setError] = useState('');
  const [message, setMessage] = useState('');
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    loadProfile();
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, []);

  async function loadProfile() {
    setError('');
    setMessage('');
    try {
      const data = await getMyProfile();
      setProfile(data);
      setName(data.name);
      setEmail(data.email);
    } catch (err) {
      setError(err.message);
    }
  }

  async function handleSave() {
    setError('');
    setMessage('');
    setLoading(true);
    try {
      const updated = await updateMyProfile({ name, email });
      setProfile(updated);
      setMessage('Profile updated successfully.');
    } catch (err) {
      setError(err.message);
    } finally {
      setLoading(false);
    }
  }

  return (
    <div className="card">
      <h2 className="title">My Profile</h2>
      <p className="muted">View and update your name and email.</p>

      {error ? <div className="errorBox">{error}</div> : null}
      {message ? <div className="card" style={{ borderColor: 'rgba(29,185,84,0.4)' }}>{message}</div> : null}

      {!profile ? (
        <div className="muted">Loading...</div>
      ) : (
        <div className="stack">
          <div className="stack">
            <label className="muted">Name</label>
            <input value={name} onChange={(e) => setName(e.target.value)} />
          </div>

          <div className="stack">
            <label className="muted">Email</label>
            <input value={email} onChange={(e) => setEmail(e.target.value)} />
          </div>

          <div className="row">
            <button className="primary" onClick={handleSave} disabled={loading}>
              {loading ? 'Saving...' : 'Save'}
            </button>
            <button onClick={loadProfile} disabled={loading}>
              Reset
            </button>
          </div>
        </div>
      )}
    </div>
  );
}

