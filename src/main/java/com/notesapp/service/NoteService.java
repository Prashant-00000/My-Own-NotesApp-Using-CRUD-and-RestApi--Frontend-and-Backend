// Service layer is optional but it is recommended because The service layer keeps your code clean, organized, and easy to manage by putting all the business logic in one place.
//It separates your logic from your controller and database, making your code clean, reusable, and easy to manage.

//🧠 What kind of logic goes in the Service layer?
//-Validations (e.g., title should not be empty)
//-Checks (e.g., note already exists?)
//-Processing (e.g., sort, filter, transform data)
//-Combining multiple DB calls
//-Sending events, notifications, etc.
//-Reusing same logic in multiple places

package com.notesapp.service;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.notesapp.model.Note;
import com.notesapp.repository.NoteRepository;
import java.util.List;
@Service
public class NoteService {

@Autowired
private NoteRepository repo;

public List <Note> getAllNotes(){
  return repo.findAll(); // This method retrieves all notes from the database.
}
public Note getNoteById(Long id){
  return repo.findById(id).orElse(null); // This method retrieves a note by its ID. If the note is not found, it returns null.
}
public Note saveNote(Note note){
  return repo.save(note); // This method saves a new note or updates an existing one in the database.

}
public void deleteNote(Long id){// we use void here because we are not returning anything.
  repo.deleteById(id);
}


  
}
