package com.notesapp.model;

import jakarta.persistence.*;

@Entity
@Table(name = "notes")
public class Note {
    
    @Id
    private Long id;
    
    @Column(nullable = false)
    private String title;
    
    @Column(columnDefinition = "TEXT")
    private String content;
    
    // Default constructor
    public Note() {}
    
    // Constructor with all fields
    public Note(Long id, String title, String content) {
        this.id = id;
        this.title = title;
        this.content = content;
    }
    
    // Constructor without ID (for auto-assignment)
    public Note(String title, String content) {
        this.title = title;
        this.content = content;
    }
    
    // Getters and Setters
    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getTitle() {
        return title;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    @Override
    public String toString() {
        return "Note{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", content='" + content + '\'' +
                '}';
    }
}
