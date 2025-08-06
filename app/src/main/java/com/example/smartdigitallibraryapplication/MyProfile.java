package com.example.smartdigitallibraryapplication;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

public class MyProfile extends AppCompatActivity {
    EditText inputID,inputName,inputEmail;
    String str_id,username,email;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_my_profile);

        inputID = findViewById(R.id.inputID);
        inputName = findViewById(R.id.inputUsername);
        inputEmail = findViewById(R.id.inputEmail);

        //show all data
        showAllUserData();
    }

    private void showAllUserData() {
        Intent intent = getIntent();
        str_id = intent.getStringExtra("ID");
        username = intent.getStringExtra("Username");
        email = intent.getStringExtra("Email");



    }

    public void update(View view){

    }
}