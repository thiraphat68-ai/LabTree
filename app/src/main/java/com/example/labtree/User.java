package com.example.labtree;

public class User {
    //Attributes
    private String name;
    protected String id;
    private String password;

    //Method
    public  String getProfile() {     //แสดงโปรไฟล์
        return "User Profile : " + this.name + "ID : " + this.id ;
    }
    public  void setName (String newName){    //เปลี่ยนชื่อ
        this.name = newName ;
    }
    public  boolean verityPassword(String input){
        if (this.password != null){
            return this.password.equals(input);
        }
        return false ;
    }
}
