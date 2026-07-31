package com.example.labtree;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import java.util.Date;
import java.util.Objects;

public class AddNoteActivity extends AppCompatActivity {
    //Attribute
    EditText title , content;
    Button addNote , BackButton ;
    TextView showNote ;
    NoteController controller ;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_note0);
        //------------------------------------------------------------------------
        title = findViewById(R.id.editTextText);
        content = findViewById(R.id.editTextText2);
        addNote = findViewById(R.id.button);

        controller = new NoteController(this);

        //----------------------------------------------------------------------
        addNote.setOnClickListener(v -> {

            String strOfTitle = title.getText().toString();
            String strOfContent = content.getText().toString();
            String strOfDate = new Date().toString();
            //.......................................................
            controller.saveNote(strOfTitle , strOfContent , strOfDate);
        });
        BackButton.setOnClickListener(v -> {
            Intent backButton = new Intent(getApplicationContext(),MainActivity.class);
            startActivity(backButton);
        });

    }
    void displayTextNote(TextNote note){
        showNote.setText(note.getSummary());
    }
}