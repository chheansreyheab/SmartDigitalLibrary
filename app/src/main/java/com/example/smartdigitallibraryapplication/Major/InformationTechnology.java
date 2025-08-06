package com.example.smartdigitallibraryapplication.Major;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.RelativeLayout;

import com.example.smartdigitallibraryapplication.BuyBook.ItBookBuyer;
import com.example.smartdigitallibraryapplication.PdfFile.pdf1;
import com.example.smartdigitallibraryapplication.R;

public class InformationTechnology extends AppCompatActivity {
    EditText urlSearch;

    RelativeLayout itBook1,itbook2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_information_technology);

        urlSearch = findViewById(R.id.url_search);

        itBook1 = findViewById(R.id.it_book1);
        itbook2 = findViewById(R.id.it_book);


        itBook1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(InformationTechnology.this, pdf1.class);
                startActivity(intent);
            }
        });

        itbook2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(InformationTechnology.this, ItBookBuyer.class);
                startActivity(intent);
            }
        });
    }
}