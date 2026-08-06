package com.example.labtree;

import java.util.ArrayList;
import java.util.List;

public class User {
    //Attributes
    private String name;
    private final String id;
    private String profile ;
    private final String password;
    private final List<AbstractNote> notes = new ArrayList<>();
//-----------------------------------------------------------------------------------
    //Method
    public User(String name , String id , String password){
        this.name = name ;
        this.id = id;
        this.password = password;
    }

    public  String getId(){
        return id ;
    }
    public String getName(){
        return name ;
    }
    public String getProfile(){
        return this.name ;
    }
    public String getPassword(){
        return password;
    }

    public void setName(String name){
        this.name = name ;
    }

    public void addNote(AbstractNote note){   //เชื่อมโน๊ตกับยูเซอร์
        note.setOwner(this);
        notes.add(note);
    }

    public void deleteNote(AbstractNote note){
        notes.remove(note);
    }
    public  List<AbstractNote> getAllNote(){
        return notes;
    }

}
