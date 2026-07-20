package com.example.labtree;

public class PremiumUser extends User{
    //Attribuse
    private  String SubEndDate ;
    private  int cloudQuota ;
    //method
    public void renewSub(){
        System.out.println("Subscription renewed.");
    }
    public  int checkLimit(){
        return  this.cloudQuota;
    }
    @Override
    public  String getProfile(){
        return "Premium User Profile | Subscription ends on : " + this.SubEndDate;
    }
}
