package com.example.labtree;

public class TextNote extends AbstractNote{
    private String content; //ประกาศตัวแปล
    //ใช้ get set
    public String getContent(){
        return content;
    }
    public void setContent(String newContent){
        this.content = newContent ;
    }

    @Override //เขียนการทำงานเฉพาะตัวจาก Method แม่
    public String getSummary() {
        return "สรุปบันทึกข้อความ : "+getTitle() + "(มีเนื้อหาความยาว " + content.length() + " ตัวอังษร )";
    }
}
