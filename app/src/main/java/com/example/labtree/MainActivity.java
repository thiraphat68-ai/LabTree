package com.example.labtree;

import android.util.Log;
import java.util.List;
import java.util.ArrayList;
        //import บรรทัด3-5
import android.os.Bundle;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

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
    //การทำงานของ TextNote
    TextNote myText = new TextNote();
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

    }

}