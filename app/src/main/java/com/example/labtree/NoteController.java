package com.example.labtree;

public class NoteController {
    //Attribute
    private  AddNoteActivity view ;
    public  NoteController(AddNoteActivity view){
        this.view = view ;
    }

    public void saveNote(String strOftitle,String strOfcontent, String strOfdate){

        TextNote tNote = new TextNote();
        tNote.setTitle(strOftitle);
        tNote.setDate(strOfdate);
        tNote.setContent(strOfcontent);
        tNote.setOwner(MainActivity.currentUser); //กำหนดเจ้าของโน๊ต
        MainActivity.noteList.add(tNote); //เอาโน๊ตไปเก็บในลิส ในmain

        view.displayTextNote(tNote);
    }
}
