package com.example.labtree;

public class Admin extends User{
    //Attribuses
    private int Adminlevel ;
    //method
    public  void banUser(String userID){
        System.out.println("User with ID " + userID + "has been banned");
    }
    @Override
    public String getProfile(){
        return "Admin Profile (Level " + this.Adminlevel + ")";
    }
}
