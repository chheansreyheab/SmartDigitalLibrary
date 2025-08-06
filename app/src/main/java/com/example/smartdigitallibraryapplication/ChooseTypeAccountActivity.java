package com.example.smartdigitallibraryapplication;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;

public class ChooseTypeAccountActivity extends AppCompatActivity {
    ImageView back_btn;
    RelativeLayout btn_student, btn_teacher, btn_other;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_choose_type_account);


        back_btn = findViewById(R.id.btn_back);
        btn_student = findViewById(R.id.student);
        btn_teacher = findViewById(R.id.teacher);
        btn_other = findViewById(R.id.other);


        back_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

            }
        });

        btn_student.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChooseTypeAccountActivity.this,SignUpAsStudentNUM.class);
                startActivity(intent);
            }
        });

        btn_teacher.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChooseTypeAccountActivity.this,SignUpAsTeacher.class);
                startActivity(intent);
            }
        });

        btn_other.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ChooseTypeAccountActivity.this,SignUpAsOther.class);
                startActivity(intent);
            }
        });

    }
}