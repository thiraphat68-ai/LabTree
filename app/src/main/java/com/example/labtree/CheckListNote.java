package com.example.labtree;

import java.util.List;

public class CheckListNote extends AbstractNote {
    private List<String> checkList ;  //เก็บข้อมูลเป็น list แบบ private
    //ใช้สำหรับ get set
    public List<String> getCheckList(){
        return checkList ;
    }
    public void setCheckList(List<String> newList){
        this.checkList = newList ;
    }

    //Method ของคลาสแม่ในรูปแบบ checkList
    @Override
    public String getSummary() {
        return "สรุปบันทึกรายการ : " + getTitle() + " ( มีทั้งหมด " + checkList.size() + " รายการที่ต้องทำ )";
    }
}
