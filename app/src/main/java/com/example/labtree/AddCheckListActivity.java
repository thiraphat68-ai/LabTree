package com.example.labtree;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class AddCheckListActivity extends AppCompatActivity {

    private List<String> tempCheckList = new ArrayList<>();
    private String savedHistory = "";

    EditText title , content ;
    Button buttonAddItem , buttonSave , buttonBack;
    TextView displayItem ;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_check_list);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        title = findViewById(R.id.editTextText3);
        content = findViewById(R.id.editTextText4);
        buttonAddItem = findViewById(R.id.button4);
        buttonSave = findViewById(R.id.button5);
        buttonBack = findViewById(R.id.button6);
        displayItem = findViewById(R.id.textView3);

        displayItem.setMovementMethod(new android.text.method.ScrollingMovementMethod());

        buttonAddItem.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String item = content.getText().toString();
                //ตรวจสอบว่าไม่ได้พิมพ์ช่องว่าง
                if (!item.trim().isEmpty()){
                    tempCheckList.add(item);  //เก็บชั่วคราว
                    content.setText("");   //เคลียร์ช่องพิมพ์

                    updateDisplay();
                }
            }
        });
        //ปุ่มกดบันทึก แล้วทำงานอะไรบ้างเมื่อกด
        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String titleText = title.getText().toString();
                //------------------------------------------------------------------
                CheckListController controller = new CheckListController
                        (AddCheckListActivity.this);
                controller.saveCheckList(titleText , tempCheckList);
                //-------------------------------------------------------------------
                android.widget.Toast.makeText(AddCheckListActivity.this,
                        "บันทึกข้อมูลลิสต์สำเร็จ", Toast.LENGTH_SHORT).show();
                savedHistory = displayItem.getText().toString() +
                        "\n--------------------------\n";

                title.setText("");
                tempCheckList.clear(); //ล้างข้อมูลลิสต์เก่า เพื่อรองรับลิสใหม่
                updateDisplay();
            }
        });
        //ปุ่มกลับหน้าหลัก
        buttonBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getApplicationContext(),MainActivity.class);
                startActivity(intent);
            }
        });
    }
    //อัพเดท หน้าจอว่าพิมพ์อะไรแล้วบ้าง
    private  void updateDisplay() {
        StringBuilder SB = new StringBuilder();

        SB.append(savedHistory); //นำลิสอันเก่าแปะไว้ข้างบน
        //-----------------------------------------------------------------
        java.text.SimpleDateFormat sdf = new java.text.SimpleDateFormat
                ("dd/MM/yyyy", java.util.Locale.getDefault());
        String currentDate = sdf.format(new java.util.Date());
        //----------------------------------------------------------------
        SB.append("รายการลิสต์ของ ").append(MainActivity.currentUser
                .getProfile()).append("\n\n");
        SB.append("(").append(currentDate).append(")\n\n"); //โชว์วันที่
        //---------------------------------------------------------------
        //วนลูปนำรายการที่เก็ยไว้ชั่วคราวมาเรียงต่อกัน
        for (int i = 0; i < tempCheckList.size(); i++) {
            SB.append(i + 1).append(". ").append(tempCheckList.get(i)).append("\n");
        }
        displayItem.setText(SB.toString()); //แสดงผลบน textview
    }
}