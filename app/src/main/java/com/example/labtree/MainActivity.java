package com.example.labtree;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.ProgressBar;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button addButton , AddList , buttonBrowse ;
    ImageView logoImage ;
    ProgressBar LoadData ;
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
    buttonBrowse = findViewById(R.id.Browse);
    LoadData = findViewById(R.id.ProgressBar);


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
    LoadData.setVisibility(View.GONE);
    buttonBrowse.setOnClickListener(new View.OnClickListener() {
        @Override
        public void onClick(View v) {
            //show progress bar
            LoadData.setVisibility(View.VISIBLE);
            //Create Thread
            new Thread(() -> {
                //Load data from DB (deley 4 seconds)
                try{
                    Thread.sleep(4000);
                }catch (InterruptedException e){}

                //return to main Thread
                runOnUiThread(() -> {

                    LoadData.setVisibility(View.GONE);
                    Intent intentBowse = new Intent(getApplicationContext(), BrowseNoteActivity.class);
                    startActivity(intentBowse);
                    finish();

                });
            }).start();
        }
    });

    logoImage = findViewById(R.id.imageView);
    logoImage.setImageResource(R.drawable.domonn);


    }
}