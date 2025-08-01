package com.notesapp.model;
import jakarta.persistence.*;
@Entity//This annotation specifies that the class is an entity and is mapped to a database table.
public class Note {
  @Id
  @GeneratedValue(strategy=GenerationType.IDENTITY)//Tells the database to auto-increment the ID whenever a new record is inserted. only works for id as we specify it as the primary key.
  private Long id;
  private String title;
  private String content;

  public Note() {
  }// Default constructor is required by JPA and JSON conversion.
  public Note(String title,String content){
    this.title=title;
    this.content=content;

  }
  //Getters and Setters;
  public Long getId(){
    return id;
  }
  
  public void setId(Long id){
    this.id = id;
  }  
   public  String getTitle(){// here Title is in capital letters cause this is a convention in Java to use camel case for variable names.
    return title;
  }
  public void setTitle(String title){
    this.title=title;
  }
  public String getContent(){
    return content;
  }
  public void setContent(String content){
    this.content=content;
  }
}
