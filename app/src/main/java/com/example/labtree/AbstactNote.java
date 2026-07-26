package com.example.labtree;

public abstract class AbstactNote {
    //Attributes
    //ต้องซ่อนข้อมูลเลยใช้ private
    private String title;
    private String createdDate;

    //Method
    //เรียกใช้ get set
    public String getTitle(){
        return title;
    }
    public void setTitle ( String newTitle){
        this.title = newTitle ;
    }
    public abstract String getSummary();

    public void setDate(String strOfDate) {
    }
    //ให้ subClass เขียนต่อ
}
