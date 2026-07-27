package com.example.labtree;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import java.util.List;
import java.util.ArrayList;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button mButton ;
    Button addButton ;
    public  static List<AbstactNote> noteList = new ArrayList<>(); //ใช้เก็บข้อมูลลิส ที่อื่นสามารถเรียกใช้ได้
    public  static User currentUser ;  //เก็บว่าใครล้อกอินอยู่
    //----------------------------------------------------------------------------------
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //-------------------------------------------------------------------------
        //event source
    //mButton = findViewById(R.id.button) ;
    addButton = findViewById(R.id.button2);
    //---------------------------------------------------------------------------------
    //event listener, and set event listener to event source
    mButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {

            Intent aboulMe = new Intent(getApplicationContext(), AboulMeActivity.class);
            startActivity(aboulMe);

        }
    });
    addButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent Addnote = new Intent(getApplicationContext(), AddNoteActivity.class);
            startActivity(Addnote);
        }
    });
    //------------------------------------------------------------------------------------
    currentUser = new User();
    currentUser.setName("miko");


    //การทำงานของ TextNote
    /*TextNote myText = new TextNote();
    myText.setTitle("เขียนโค้ดสนุกมาก");
    myText.setContent("แต่เข้าใจยากไปนิดนึง");

    //การทำงานของ checkList
    CheckListNote myTask = new CheckListNote();
    myTask.setTitle("การเป็นคนปกติ");

    List<String> normalHuman = new ArrayList<>();
    normalHuman.add("ไม่แปลงร่าง");
    normalHuman.add("ไม่ตะโกนเรื่องไร้สาระ");
    normalHuman.add("ไม่รู้แล้ว ขอให้ทุกคนเป็นคนปกติ");
    myTask.setCheckList(normalHuman);

    //แสดงผลออกหน้าlogcat
    Log.d("OOP_TEST", "   ผลลัพธ์ของ TextNote   ");
    Log.d("OOP_TEST","ชื่อหัวข้อ : " + myText.getTitle());
    Log.d("OOP_TEST" , myText.getSummary());

    Log.d("OOP_TEST", "   ผลลัพธ์ของ CheckListNote   ");
    Log.d("OOP_TEST","ชื่อหัวข้อ : " + myTask.getTitle());
    Log.d("OOP_TEST" , myTask.getSummary());

    //เรียกใช้ classUser
    Log.d("OOP_TEST","Userทดสอบๆๆ ");
    User normalUser = new User();  //new Ofject of ClassUser

    normalUser.setName("Mumumama");   //use method of User
    Log.d("OOP_TEST",normalUser.getProfile());

    boolean isPasswordCorrect = normalUser.verityPassword("123456");  //verity Password
    Log.d("OOP_TEST","Password correct? : " + isPasswordCorrect);

    Log.d("OOP_TEST", "Adminทดสอบๆๆ");
    Admin myAdmin = new Admin() ;  //new opject of Admin
    myAdmin.setName("แอดมินเองฮ่าฮ่า");
    Log.d("OOP_TEST",myAdmin.getProfile());
    myAdmin.banUser("User888");

    Log.d("OOP_TEST", "premiumUserทดสอบๆๆ");
    PremiumUser vipUser = new PremiumUser();  //new opject of PremiumUser
    vipUser.setName("กาก้าก๊าก๋า");

    vipUser.renewSub(); //เรียกใช้method เฉพาะตัวของPremiumUser
    Log.d("OOP_TEST","Cloud Quota : " + vipUser.checkLimit() + "GB");*/
    }
}