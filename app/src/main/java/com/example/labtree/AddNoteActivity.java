package com.example.labtree;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.Date;

public class AddNoteActivity extends AppCompatActivity {

    Button addNote , backButton ;
    EditText title , content ;
    TextView showNote ;
    NoteController controller;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //เชื่อมไอดี
        title = findViewById(R.id.editTextText);
        content = findViewById(R.id.editTextText2);
        addNote = findViewById(R.id.button);
        backButton = findViewById(R.id.button3);
        showNote = findViewById(R.id.textView);

        controller = new NoteController(this);
        showNote.setMovementMethod(new android.text.method.ScrollingMovementMethod());

        //------------------------------------------------
        addNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String strOfTitle = title.getText().toString();
                String strOfContent = content.getText().toString();
                String strOfDate = new Date().toString();

                controller.saveNote(strOfTitle , strOfContent , strOfDate);

                updateNoteDisplay();
            }
        });
        backButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent MainAT = new Intent(getApplicationContext(), MainActivity.class);
                startActivity(MainAT);
            }
        });
    }
    public void updateNoteDisplay(){
        StringBuilder SB = new StringBuilder();
        SB.append("โน๊ตทั้งหมดของ ").append(MainActivity.currentUser.getProfile()).append(" \n");

        for (AbstractNote note : MainActivity.currentUser.getAllNote()){
            SB.append(note.getSummary()).append(" \n   \n ");
        }
        showNote.setText(SB.toString());
    }
}