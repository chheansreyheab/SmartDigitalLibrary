package com.example.smartdigitallibraryapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.Major.Accounting;
import com.example.smartdigitallibraryapplication.Major.Business;
import com.example.smartdigitallibraryapplication.Major.English;
import com.example.smartdigitallibraryapplication.Major.Entrepreneurship;
import com.example.smartdigitallibraryapplication.Major.FinanceBanking;
import com.example.smartdigitallibraryapplication.Major.InformationTechnology;
import com.example.smartdigitallibraryapplication.Major.Law;
import com.example.smartdigitallibraryapplication.Major.Management;
import com.example.smartdigitallibraryapplication.Major.Marketing;
import com.example.smartdigitallibraryapplication.Major.Tourism;

public class ThirdYear extends AppCompatActivity {
    RelativeLayout it,tourism,law,english,management,marketing,accounting,financeBanking,business,entrepreneurship;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_third_year);

        entrepreneurship = findViewById(R.id.entrepreneurship);
        entrepreneurship.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Entrepreneurship.class);
                startActivity(intent);
            }
        });

        business = findViewById(R.id.BusinessEconomics);
        business.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Business.class);
                startActivity(intent);
            }
        });

        financeBanking = findViewById(R.id.FinanceandBanking);
        financeBanking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, FinanceBanking.class);
                startActivity(intent);
            }
        });

        accounting = findViewById(R.id.Accounting);
        accounting.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Accounting.class);
                startActivity(intent);
            }
        });

        marketing = findViewById(R.id.Marketing);
        marketing.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Marketing.class);
                startActivity(intent);
            }
        });

        management = findViewById(R.id.management);
        management.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Management.class);
                startActivity(intent);
            }
        });

        law = findViewById(R.id.law);
        law.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Law.class);
                startActivity(intent);
            }
        });
        english = findViewById(R.id.English);
        english.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, English.class);
                startActivity(intent);
            }
        });

        tourism = findViewById(R.id.tourism);
        tourism.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, Tourism.class);
                startActivity(intent);
            }
        });
        it = findViewById(R.id.it);
        it.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ThirdYear.this, InformationTechnology.class);
                startActivity(intent);
            }
        });
    }
}