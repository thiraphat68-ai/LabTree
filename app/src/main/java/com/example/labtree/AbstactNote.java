package com.example.labtree;

import android.view.ViewTreeObserver;

public abstract class AbstactNote {
    //Attributes
    //ต้องซ่อนข้อมูลเลยใช้ private
    private String title;
    private String createdDate;
    private  User owner ;
    //Method
    //เรียกใช้ get set
    //--------------------------------------------------------
    public String getTitle(){
        return title;
    }
    public void setTitle ( String newTitle){
        this.title = newTitle ;
    }
    //-----------------------------------------------------
    public abstract String getSummary();
    //-------------------------------------------------------
    public  String getDate(){  //ไว้เรียกบอกเวลา
        return createdDate;
    }
    public void setDate(String strOfDate) {
    }
    //----------------------------------------------------------
    public User getOwner(){  //เรียกใช้ get/set ของOwner(เจ้าของ)
        return owner ;
    }
    public  void setOwner(User owner){
        this.owner = owner ;
    }
}
