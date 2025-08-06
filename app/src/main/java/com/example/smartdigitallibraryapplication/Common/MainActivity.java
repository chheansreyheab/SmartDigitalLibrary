package com.example.smartdigitallibraryapplication.Common;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.view.WindowManager;
import android.widget.ImageView;

import com.example.smartdigitallibraryapplication.FirstPage;
import com.example.smartdigitallibraryapplication.R;

public class MainActivity extends AppCompatActivity {

    private static int SPLASH_TIMER = 4000;

    ImageView backgroundImg;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_main);


        backgroundImg = findViewById(R.id.img_splash_screen);

        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
                Intent intent = new Intent(MainActivity.this, FirstPage.class);
                startActivity(intent);
                finish();

            }
        }, SPLASH_TIMER);
    }

}