package com.example.labtree;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public abstract class AbstractNote {
    //Attributes
    private String title;
    private String content;
    private Date createdDate;
    private  User owner ;

    public AbstractNote(String title , String content){
        this.title = title ;
        this.content = content ;
        this.createdDate = new Date();
    }

    public AbstractNote() {

    }

    //--------------------------------------------------------
    public String getTitle(){
        return title;
    }
    public void setTitle ( String title){
        this.title = title ;
    }
    //----------------------------------------------------------
    public String getContent(){
        return content;
    }
    public void setContent(String content){
        this.content = content;
    }
    //----------------------------------------------------------
    public Date getCreatedDate(){
        return createdDate;
    }
    public void setCreatedDate(Date createdDate){
        this.createdDate = createdDate ;
    }
    //----------------------------------------------------------
    abstract String getSummary();
    //----------------------------------------------------------
    public void setDate(String strOfDate) {
    }
    //----------------------------------------------------------
    public User getOwner(){  //เรียกใช้ get/set ของOwner(เจ้าของ)
        return owner ;
    }
    public  void setOwner(User owner){
        this.owner = owner ;
    }
    //----------------------------------------------------------
    public String formatDate(){
        SimpleDateFormat SimDate = new SimpleDateFormat
                ("dd/MM/yyyy", Locale.getDefault());
        return SimDate.format(createdDate);
    }
}
