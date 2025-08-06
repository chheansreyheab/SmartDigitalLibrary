package com.example.smartdigitallibraryapplication.BuyBook;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.R;
import com.example.smartdigitallibraryapplication.ThankyouPurchase;

public class aba extends AppCompatActivity {

    Button buy_btn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aba);

        buy_btn = findViewById(R.id.btn_buy);
        buy_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(aba.this, ThankyouPurchase.class);
                startActivity(intent);
            }
        });
    }
}