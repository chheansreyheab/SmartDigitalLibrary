package com.example.smartdigitallibraryapplication.BuyBook;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import com.example.smartdigitallibraryapplication.R;

public class ItBookBuyer extends AppCompatActivity {

    Button buy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_it_book_buyer);

        buy = findViewById(R.id.btn_buy);

        buy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(ItBookBuyer.this,PaymentMethod.class);
                startActivity(intent);
            }
        });
    }
}