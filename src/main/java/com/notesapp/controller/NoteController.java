package com.notesapp.controller;
import com.notesapp.model.Note;
import com.notesapp.service.NoteService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController////This class will answer API requests (like from Postman or a frontend app).
@RequestMapping("/notes")//All URLs in this file will start with /notes.

public class NoteController {
  @Autowired// This tells Spring to automatically create an instance of NoteService and use it here.
  private NoteService ser;

@GetMapping//This method will run when someone visits /notes with a GET request.
public List<Note> getNotes(){
  return ser.getAllNotes();


}
@GetMapping("/{id}")//This method will get the note with the specifies id.
public Note getNotesByid(@PathVariable Long id){//@PathVariable is used to extract values from the URL and give them to your method as input.
  return ser.getNoteById(id);
}
@PostMapping//This method will run when someone sends a POST request to /notes.
public Note createNote(@RequestBody Note note){
  return ser.saveNote(note);
}
@PutMapping("/{id}")//This method will run when someone sends a PUT request to /notes/{id}.
public Note updateNote(@PathVariable Long id, @RequestBody Note note){
  Note existing =ser.getNoteById(id);
  if(existing !=null){
    existing.setTitle(note.getTitle());
    existing.setContent(note.getContent());
    return ser.saveNote(existing);
  }else{
    return null; // or throw an exception if you prefer
  }
}
@DeleteMapping("/{id}")//This method will run when someone sends a DELETE request to /notes/{id}.
public void deleteNote(@PathVariable Long id){
  ser.deleteNote(id);
}
  
}
