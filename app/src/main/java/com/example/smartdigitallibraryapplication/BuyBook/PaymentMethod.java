package com.example.smartdigitallibraryapplication.BuyBook;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.RelativeLayout;

import androidx.appcompat.app.AppCompatActivity;

import com.example.smartdigitallibraryapplication.R;

public class PaymentMethod extends AppCompatActivity {
    RelativeLayout aba;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_method);

        aba = findViewById(R.id.aba);
        aba.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(PaymentMethod.this,aba.class);
                startActivity(intent);
            }
        });

    }
}