package com.example.labtree;

import java.util.ArrayList;
import java.util.List;

public class CheckListController {
    //Attribute
    private AddCheckListActivity view;
    //รับหน้าจอลิสต์เข้ามา
    public CheckListController(AddCheckListActivity view){
        this.view = view ;
    }
    //Method สำหรับบันทึกเช็คลิสต์--------------------------------------------------
    public void saveCheckList(String strOfTitle , List<String> strOfList){
        CheckListNote cNote = new CheckListNote(strOfTitle, "");
        cNote.setCheckList(new ArrayList<>(strOfList));  //นำข้อมูลลิศต์ใส่เข้าไป
        cNote.setOwner(MainActivity.currentUser);  //กำหนดเจ้าของ
        MainActivity.currentUser.addNote(cNote);  //เอาโน๊ตไปเก็บในลิสต์ของ User หลัก
    }
}
