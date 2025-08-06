package com.example.smartdigitallibraryapplication.Major;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.PdfFile.BookPreviewMarketing1;
import com.example.smartdigitallibraryapplication.R;

public class Marketing extends AppCompatActivity {
    RelativeLayout marketing1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_marketing);

        marketing1 = findViewById(R.id.marketing1);
        marketing1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Marketing.this, BookPreviewMarketing1.class);
                startActivity(intent);
            }
        });
    }
}