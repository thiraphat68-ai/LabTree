package com.example.labtree;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executors;

public class BrowseNoteActivity extends AppCompatActivity {

    ImageView Question ;
    Button buttonSearch , backMain;
    ProgressBar searchProgressBar;
    EditText Search ;
    TextView showNote;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_browse_note);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        backMain = findViewById(R.id.button9);
        searchProgressBar = findViewById(R.id.progressBar2);
        buttonSearch = findViewById(R.id.button8);
        Search = findViewById(R.id.editTextText5);
        showNote = findViewById(R.id.textViewNoteList);
        showNote.setMovementMethod(new android.text.method.ScrollingMovementMethod());

        searchProgressBar.setVisibility(View.GONE);

        buttonSearch.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // 1. แสดง ProgressBar ระหว่างโหลดข้อมูลค้นหา
                searchProgressBar.setVisibility(View.VISIBLE);

                new Thread(() -> {
                    try {
                        // 3. ดีเลย์ 2 วินาที
                        Thread.sleep(2000);
                    } catch (InterruptedException e) {}
                    // หลังโหลดเสร็จ แสดงข้อความ "ไม่พบข้อมูล"
                    runOnUiThread(() -> {
                        // ซ่อน ProgressBar
                        searchProgressBar.setVisibility(View.GONE);
                        Toast.makeText(BrowseNoteActivity.this, "ไม่พบข้อมูล",
                                Toast.LENGTH_SHORT).show();

                    });
                }).start();
            }
        });
        backMain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent backMain = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(backMain);
            }
        });
        //load data from db
        Executors.newSingleThreadExecutor().execute(() -> {
            List<NoteEntity> entities = AppDatabase.getInstance(this).noteDao().getAll();
            List<AbstractNote> notes = new ArrayList<>();
            for (NoteEntity e : entities) {
                notes.add(NoteMapper.fromEntity(e));
            }

            // display on UI thread
            runOnUiThread(() -> {
                StringBuilder sb = new StringBuilder();
                for (AbstractNote n : notes) {
                    if (n != null) {
                        sb.append(n.getSummary()).append("\n\n");
                    }
                }
                showNote.setText(sb.toString());
            });
        });

        Question = findViewById(R.id.imageView3);
        Question.setImageResource(R.drawable.gr);
    }
}