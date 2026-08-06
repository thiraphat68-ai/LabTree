package com.example.labtree;

public class TextNote extends AbstractNote{
    public TextNote(String title , String content){
        super(title, content);
    }

    public TextNote() {
    }

    public TextNote(String strOftitle, String strOfcontent, String strOfdate) {
        super(strOftitle, strOfcontent );
    }

    @Override
    public String getSummary() {
        String content = getContent();
        if (content == null) {
            content = " ";
        }
        return "(" + formatDate() + ")" + "\nชื่อโน๊ต : "+getTitle() + "\nข้อความ : " + getContent();
    }
}