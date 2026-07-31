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
    Button addButton = findViewById(R.id.button2);
    //---------------------------------------------------------------------------------
    //event listener, and set event listener to event source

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

    }
}