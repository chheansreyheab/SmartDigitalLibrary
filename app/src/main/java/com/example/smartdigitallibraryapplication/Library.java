package com.example.smartdigitallibraryapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.Books.AccountingLibrary;
import com.example.smartdigitallibraryapplication.Books.ITLibrary;
import com.example.smartdigitallibraryapplication.PdfFile.pdf2;
import com.example.smartdigitallibraryapplication.PdfFile.pdf3;
import com.example.smartdigitallibraryapplication.PdfFile.pdf4;
import com.example.smartdigitallibraryapplication.User.UserHomePage;
import com.google.android.material.bottomnavigation.BottomNavigationView;

public class Library extends AppCompatActivity {
    BottomNavigationView bottomNavigationView;

    TextView txt_IT,txt_Accounting,txt_Business,txt_English;
    RelativeLayout pdf2_view,pdf3_view,pdf4_view;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_library);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.library);

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()){
                    case R.id.library:
                        return true;
                    case R.id.home:
                        startActivity(new Intent(getApplicationContext(), UserHomePage.class));
                        overridePendingTransition(0,0);
                        return true;
                    case R.id.download:
                        startActivity(new Intent(getApplicationContext(), Download_Bar.class));
                        overridePendingTransition(0,0);
                        return true;
                }
                return false;
            }
        });

        txt_IT = findViewById(R.id.txt_IT);
        txt_IT.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Library.this, ITLibrary.class);
                startActivity(intent);
            }
        });

        txt_Accounting = findViewById(R.id.txt_Accounting);
        txt_Accounting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Library.this, AccountingLibrary.class);
                startActivity(intent);
            }
        });

        pdf2_view = findViewById(R.id.pdf2);
        pdf2_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Library.this, pdf2.class);
                startActivity(intent);
            }
        });
        pdf3_view = findViewById(R.id.pdf3);
        pdf3_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Library.this, pdf3.class);
                startActivity(intent);
            }
        });
        pdf4_view = findViewById(R.id.pdf4);
        pdf4_view.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Library.this, pdf4.class);
                startActivity(intent);
            }
        });
    }
}