import React, { useState, useEffect } from 'react';
import './App.css';

function App() {
  const [notes, setNotes] = useState([]);
  const [title, setTitle] = useState('');
  const [content, setContent] = useState('');
  const [customId, setCustomId] = useState('');
  const [editingNote, setEditingNote] = useState(null);
  const [loading, setLoading] = useState(false);

  const API_BASE_URL = 'http://localhost:8080/api/notes';

  // Fetch all notes
  const fetchNotes = async () => {
    try {
      setLoading(true);
      const response = await fetch(API_BASE_URL);
      const data = await response.json();
      setNotes(data);
    } catch (error) {
      console.error('Error fetching notes:', error);
    } finally {
      setLoading(false);
    }
  };

  // Create note with custom ID or auto-assign
  const createNote = async (e) => {
    e.preventDefault();
    if (!title.trim() || !content.trim()) return;

    try {
      setLoading(true);
      const noteData = { title, content };
      
      let response;
      if (customId.trim()) {
        // Create with custom ID
        response = await fetch(`${API_BASE_URL}/${customId}`, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(noteData)
        });
      } else {
        // Auto-assign ID
        response = await fetch(API_BASE_URL, {
          method: 'POST',
          headers: { 'Content-Type': 'application/json' },
          body: JSON.stringify(noteData)
        });
      }

      if (response.ok) {
        const newNote = await response.json();
        setNotes([...notes, newNote]);
        setTitle('');
        setContent('');
        setCustomId('');
      }
    } catch (error) {
      console.error('Error creating note:', error);
    } finally {
      setLoading(false);
    }
  };

  // Update note
  const updateNote = async (id) => {
    if (!title.trim() || !content.trim()) return;

    try {
      setLoading(true);
      const response = await fetch(`${API_BASE_URL}/${id}`, {
        method: 'PUT',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ title, content })
      });

      if (response.ok) {
        const updatedNote = await response.json();
        setNotes(notes.map(note => note.id === id ? updatedNote : note));
        setTitle('');
        setContent('');
        setEditingNote(null);
      }
    } catch (error) {
      console.error('Error updating note:', error);
    } finally {
      setLoading(false);
    }
  };

  // Delete note
  const deleteNote = async (id) => {
    try {
      setLoading(true);
      const response = await fetch(`${API_BASE_URL}/${id}`, {
        method: 'DELETE'
      });

      if (response.ok) {
        setNotes(notes.filter(note => note.id !== id));
      }
    } catch (error) {
      console.error('Error deleting note:', error);
    } finally {
      setLoading(false);
    }
  };

  // Start editing
  const startEdit = (note) => {
    setEditingNote(note);
    setTitle(note.title);
    setContent(note.content);
  };

  // Cancel editing
  const cancelEdit = () => {
    setEditingNote(null);
    setTitle('');
    setContent('');
  };

  // Load notes on component mount
  useEffect(() => {
    fetchNotes();
  }, []);

  return (
    <div className="App">
      <div className="container">
        <header className="header">
          <h1>📝 Notes App</h1>
          <p>Create, manage, and organize your notes with custom IDs!</p>
        </header>

        {/* Create/Edit Form */}
        <div className="form-container">
          <h2>{editingNote ? 'Edit Note' : 'Create New Note'}</h2>
          <form onSubmit={editingNote ? (e) => { e.preventDefault(); updateNote(editingNote.id); } : createNote}>
            <div className="form-group">
              <label>Custom ID (optional):</label>
              <input
                type="number"
                value={customId}
                onChange={(e) => setCustomId(e.target.value)}
                placeholder="Enter custom ID (e.g., 14, 23, 32)"
                disabled={editingNote !== null}
              />
            </div>
            <div className="form-group">
              <label>Title:</label>
              <input
                type="text"
                value={title}
                onChange={(e) => setTitle(e.target.value)}
                placeholder="Enter note title"
                required
              />
            </div>
            <div className="form-group">
              <label>Content:</label>
              <textarea
                value={content}
                onChange={(e) => setContent(e.target.value)}
                placeholder="Enter note content"
                rows="4"
                required
              />
            </div>
            <div className="form-actions">
              {editingNote ? (
                <>
                  <button type="submit" className="btn btn-primary" disabled={loading}>
                    {loading ? 'Updating...' : 'Update Note'}
                  </button>
                  <button type="button" className="btn btn-secondary" onClick={cancelEdit}>
                    Cancel
                  </button>
                </>
              ) : (
                <button type="submit" className="btn btn-primary" disabled={loading}>
                  {loading ? 'Creating...' : 'Create Note'}
                </button>
              )}
            </div>
          </form>
        </div>

        {/* Notes List */}
        <div className="notes-container">
          <h2>Your Notes ({notes.length})</h2>
          {loading && <div className="loading">Loading...</div>}
          {notes.length === 0 && !loading ? (
            <div className="empty-state">
              <p>No notes yet. Create your first note above!</p>
            </div>
          ) : (
            <div className="notes-grid">
              {notes.map(note => (
                <div key={note.id} className="note-card">
                  <div className="note-header">
                    <span className="note-id">ID: {note.id}</span>
                    <div className="note-actions">
                      <button 
                        className="btn btn-small btn-edit"
                        onClick={() => startEdit(note)}
                      >
                        ✏️
                      </button>
                      <button 
                        className="btn btn-small btn-delete"
                        onClick={() => deleteNote(note.id)}
                      >
                        🗑️
                      </button>
                    </div>
                  </div>
                  <h3 className="note-title">{note.title}</h3>
                  <p className="note-content">{note.content}</p>
                </div>
              ))}
            </div>
          )}
        </div>
      </div>
    </div>
  );
}

export default App;
