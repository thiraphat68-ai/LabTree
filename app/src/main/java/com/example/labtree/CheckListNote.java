package com.example.labtree;

import java.util.ArrayList;
import java.util.List;

public class CheckListNote extends AbstractNote {
    private List<String> CheckList ;  //เก็บข้อมูลเป็น list
    public CheckListNote(String title , String content ){
        super(title,content);
        this.CheckList = new ArrayList<>();
    }
    //ใช้สำหรับ get set
    public List<String> getCheckList(){
        return CheckList ;
    }
    public void setCheckList( List<String> CheckList){
        this.CheckList = CheckList ;
    }
    //Method ของคลาสแม่ในรูปแบบ checkList
    @Override
    public String getSummary() {
        String owner = (getOwner() != null ) ?
                getOwner().getProfile() : "Don Have User";
        return "สรุปบันทึกรายการ : " + getTitle() + " " +
                "( มีทั้งหมด " + CheckList.size() + " รายการที่ต้องทำ )";
    }
}