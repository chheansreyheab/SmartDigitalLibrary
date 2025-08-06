package com.example.smartdigitallibraryapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ThankyouFeedback extends AppCompatActivity {

    Button btn_OK;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_thankyou_feedback);

        btn_OK = findViewById(R.id.btn_ok);
        btn_OK.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThankyouFeedback.this,Contact_Us.class);
                startActivity(intent);
            }
        });
    }
}