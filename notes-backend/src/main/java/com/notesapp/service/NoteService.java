package com.notesapp.service;

import com.notesapp.model.Note;
import com.notesapp.repository.NoteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class NoteService {
    
    @Autowired
    private NoteRepository noteRepository;
    
    // Get all notes
    public List<Note> getAllNotes() {
        return noteRepository.findAll();
    }
    
    // Get note by ID
    public Optional<Note> getNoteById(Long id) {
        return noteRepository.findById(id);
    }
    
    // Create note with custom ID or auto-assign
    public Note createNote(Note note) {
        // If ID is provided, use it directly
        if (note.getId() != null) {
            // Check if ID already exists
            if (noteRepository.findById(note.getId()).isPresent()) {
                throw new RuntimeException("Note with ID " + note.getId() + " already exists!");
            }
            return noteRepository.save(note);
        }
        
        // If no ID provided, find the next available ID
        List<Note> allNotes = noteRepository.findAll();
        Long nextId = 1L;
        
        if (!allNotes.isEmpty()) {
            // Get all existing IDs and sort them
            List<Long> existingIds = allNotes.stream()
                    .map(Note::getId)
                    .sorted()
                    .collect(java.util.stream.Collectors.toList());
            
            // Find the first gap in the sequence, or use the next number after the highest
            for (Long id = 1L; id <= existingIds.get(existingIds.size() - 1) + 1; id++) {
                if (!existingIds.contains(id)) {
                    nextId = id;
                    break;
                }
            }
        }
        
        note.setId(nextId);
        return noteRepository.save(note);
    }
    
    // Update note
    public Note updateNote(Long id, Note noteDetails) {
        Optional<Note> optionalNote = noteRepository.findById(id);
        if (optionalNote.isPresent()) {
            Note note = optionalNote.get();
            note.setTitle(noteDetails.getTitle());
            note.setContent(noteDetails.getContent());
            return noteRepository.save(note);
        }
        return null;
    }
    
    // Delete note
    public boolean deleteNote(Long id) {
        if (noteRepository.existsById(id)) {
            noteRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
