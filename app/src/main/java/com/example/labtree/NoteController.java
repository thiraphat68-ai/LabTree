package com.example.labtree;

public class NoteController {
    //Attribute
    private  AddNoteActivity view ;
    public  NoteController(AddNoteActivity view){
        this.view = view ;
    }

    public void saveNote(String strOftitle,String strOfcontent, String strOfdate){

        TextNote tNote = new TextNote(strOftitle, strOfcontent, strOfdate);
        tNote.setOwner(MainActivity.currentUser); //กำหนดเจ้าของโน๊ต
        MainActivity.currentUser.addNote(tNote);

    }
}