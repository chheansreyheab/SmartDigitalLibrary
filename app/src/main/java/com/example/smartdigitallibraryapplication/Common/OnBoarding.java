package com.example.smartdigitallibraryapplication.Common;

import android.content.Intent;
import android.os.Bundle;
import android.text.Html;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager.widget.ViewPager;

import com.example.smartdigitallibraryapplication.HelperClasses.SliderAdapter;
import com.example.smartdigitallibraryapplication.R;
import com.example.smartdigitallibraryapplication.SignInActivity;
import com.example.smartdigitallibraryapplication.User.UserHomePage;

public class OnBoarding extends AppCompatActivity {
    ViewPager viewPager;
    LinearLayout dotsLayout;
    TextView[] dots;
    SliderAdapter sliderAdapter;
    Button letGetStarted;
    Animation animation;
    int currentPos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_on_boarding);

        viewPager = findViewById(R.id.slider);
        dotsLayout = findViewById(R.id.dots);
        letGetStarted = findViewById(R.id.btn_get_started);

        sliderAdapter = new SliderAdapter(this);
        viewPager.setAdapter(sliderAdapter);

        addDots(0);
        viewPager.addOnPageChangeListener(changeListener);

    }
    public void skip(View view){
        startActivity(new Intent(this, UserHomePage.class));
        finish();
    }
    public void next(View view){
        viewPager.setCurrentItem(currentPos + 1);
    }
    private void addDots(int position){

        dots = new TextView[4];
        dotsLayout.removeAllViews();

        for(int i=0; i<dots.length; i++){
            dots[i] = new TextView(this);
            dots[i].setText(Html.fromHtml("&#8226;"));
            dots[i].setTextSize(35);

            dotsLayout.addView(dots[i]);
        }
        if(dots.length > 0){
            dots[position].setTextColor(getResources().getColor(R.color.color_primary));
        }
    }
    ViewPager.OnPageChangeListener changeListener = new ViewPager.OnPageChangeListener() {
        @Override
        public void onPageScrolled(int position, float positionOffset, int positionOffsetPixels) {

        }

        @Override
        public void onPageSelected(int position) {
            addDots(position);
            currentPos = position;

            if(position == 0){
                letGetStarted.setVisibility(View.INVISIBLE);
            }else if(position == 1){
                letGetStarted.setVisibility(View.INVISIBLE);
            }else if(position == 2){
                letGetStarted.setVisibility(View.INVISIBLE);
            }else{
                animation = AnimationUtils.loadAnimation(OnBoarding.this,R.anim.bottom_anim);
                letGetStarted.setAnimation(animation);
                letGetStarted.setVisibility(View.VISIBLE);
            }
            letGetStarted.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(OnBoarding.this, SignInActivity.class);
                    startActivity(intent);
                }
            });
        }

        @Override
        public void onPageScrollStateChanged(int state) {

        }
    };
}