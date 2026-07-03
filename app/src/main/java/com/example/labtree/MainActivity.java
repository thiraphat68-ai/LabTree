package com.example.labtree;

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
        Note note1 = new Note();
        Note note2 = new Note();
        User userA = new User();

        note1.title = "Coding";
        note1.content = "ClassCode";
        note1.createdDate = "3 July 2026";
        note1.getSummary();

        note2.title = "Hoh!";
        note2.content = "Haha";
        note2.createdDate = "3 July 2026";
        note2.getSummary();

        userA.name = "Yah!";
        userA.id = "6812247063";
        userA.password = "1234";
        userA.getUser();

    }

}