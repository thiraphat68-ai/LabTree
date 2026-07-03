package com.example.labtree;

public class Note {
    //Attributes
    String title;
    String content;
    String createdDate;

    //Method
    void getSummary(){
        System.out.println(title+"  "+content +"  "+createdDate);
    }
}
