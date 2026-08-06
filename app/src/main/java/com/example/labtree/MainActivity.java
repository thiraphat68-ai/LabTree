package com.example.labtree;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button addButton , AddList;
    public static User currentUser = new User("AOM" , "7063" , "6812247063");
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
    //--------------------------------------------------------------------------------
    // event source
    addButton = findViewById(R.id.button2);
    AddList = findViewById(R.id.button7);
    //---------------------------------------------------------------------------------
    //event listener, and set event listener to event source
    addButton.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            Intent AddNote = new Intent(getApplicationContext(),AddNoteActivity.class);
            startActivity(AddNote);
        }
    });
    AddList.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View view) {
            Intent intentAddList = new Intent(getApplicationContext(), AddCheckListActivity.class);
            startActivity(intentAddList);
        }
    });
    }
}