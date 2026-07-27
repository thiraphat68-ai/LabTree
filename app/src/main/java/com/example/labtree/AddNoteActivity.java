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
    //Atribute
    EditText title , content;
    Button addNote , BackButton ;
    TextView showNote ;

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
        //------------------------------------------------------------------------
        title = findViewById(R.id.editTextText);
        content = findViewById(R.id.editTextText2);
        addNote = findViewById(R.id.button4);
        showNote = findViewById(R.id.textView4);
        BackButton = findViewById(R.id.button3);

        //----------------------------------------------------------------------
        addNote.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String strOfTitle = title.getText().toString();
                String strOfContent = content.getText().toString();
                String strOfDate = new Date().toString();
            //.......................................................
                //set data of textNote
                TextNote tNote = new TextNote();
                tNote.setTitle(strOfTitle);
                tNote.setDate(strOfDate);
                tNote.setContent(strOfContent);
                tNote.setOwner(MainActivity.currentUser); //กำหนดเจ้าของโน๊ต
                MainActivity.noteList.add(tNote); //เอาโน๊ตไปเก็บในลิส ในmain

                showNote.setText(tNote.getSummary());
            }
            //---------------------------------------------------------------------------
        });
        BackButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent backButton = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(backButton);
            }
        });




    }
}