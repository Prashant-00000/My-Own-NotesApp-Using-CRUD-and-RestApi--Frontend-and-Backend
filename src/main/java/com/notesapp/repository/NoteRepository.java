//A repository is how your code talks to the database.
package com.notesapp.repository;
import com.notesapp.model.Note;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NoteRepository extends JpaRepository<Note, Long> {//I am creating an interface called NoteRepository that can automatically talk to the database to save, find, update, or delete Note objects using their ID (which is of type Long)."
    // JpaRepository provides methods for CRUD operations and more.
    // No need to implement anything here, Spring Data JPA will handle it.
  
}
