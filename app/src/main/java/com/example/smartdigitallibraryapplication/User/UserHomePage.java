package com.example.smartdigitallibraryapplication.User;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.RelativeLayout;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.drawerlayout.widget.DrawerLayout;

import com.denzcoskun.imageslider.ImageSlider;
import com.denzcoskun.imageslider.models.SlideModel;
import com.example.smartdigitallibraryapplication.AppBarMain;
import com.example.smartdigitallibraryapplication.Download_Bar;
import com.example.smartdigitallibraryapplication.First_Year;
import com.example.smartdigitallibraryapplication.ForthYear;
import com.example.smartdigitallibraryapplication.Library;
import com.example.smartdigitallibraryapplication.R;
import com.example.smartdigitallibraryapplication.SecondYear;
import com.example.smartdigitallibraryapplication.ThirdYear;
import com.example.smartdigitallibraryapplication.databinding.ActivityUserHomePageBinding;
import com.google.android.material.bottomnavigation.BottomNavigationView;

import java.util.ArrayList;
import java.util.List;

public class UserHomePage extends AppBarMain {
    ActivityUserHomePageBinding activityUserHomePageBinding;
    RelativeLayout first_year,second_year,third_year,fourth_year;
    BottomNavigationView bottomNavigationView;
    private DrawerLayout drawerLayout;



    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN,WindowManager.LayoutParams.FLAG_FULLSCREEN);
        activityUserHomePageBinding = ActivityUserHomePageBinding.inflate(getLayoutInflater());
        setContentView(activityUserHomePageBinding.getRoot());

        ImageSlider imageSlider = findViewById(R.id.image_slider);
        List<SlideModel> slideModels = new ArrayList<>();
        slideModels.add(new SlideModel(R.drawable.artboard1));
        slideModels.add(new SlideModel(R.drawable.banner2));
        slideModels.add(new SlideModel(R.drawable.artboard3));

        imageSlider.setImageList(slideModels,true);


        first_year = findViewById(R.id.first_year);
        second_year = findViewById(R.id.second_year);
        third_year = findViewById(R.id.third_year);
        fourth_year = findViewById(R.id.fourth_year);
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
        bottomNavigationView.setSelectedItemId(R.id.home);

//        bottomNavigationView.setOnItemReselectedListener(new NavigationBarView.OnItemReselectedListener() {
//            @Override
//            public void onNavigationItemReselected(@NonNull MenuItem item) {
//                switch (item.getItemId()){
//                    case R.id.home:
//                        return;
//                    case R.id.library:
//                        startActivity(new Intent(getApplicationContext(), Library.class));
//                        overridePendingTransition(0,0);
//                        break;
//                    case R.id.download:
//                        startActivity(new Intent(getApplicationContext(), Download_Bar.class));
//                        overridePendingTransition(0,0);
//                        break;
//                    default:
//                }
//
//
//                return;
//            }
//        });


        first_year.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserHomePage.this, First_Year.class);
                startActivity(intent);
            }
        });
        second_year.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserHomePage.this,SecondYear.class);
                startActivity(intent);
            }
        });
        third_year.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserHomePage.this, ThirdYear.class);
                startActivity(intent);
            }
        });
        fourth_year.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(UserHomePage.this, ForthYear.class);
                startActivity(intent);
            }
        });

        bottomNavigationView.setOnNavigationItemSelectedListener(new BottomNavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                switch (item.getItemId()){
                    case R.id.home:
                        return true;
                    case R.id.library:
                        startActivity(new Intent(getApplicationContext(), Library.class));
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



    }

//    @Override
//    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
//        getMenuInflater().inflate(R.menu.menu_toolbar,menu);
//        MenuItem menuItem = menu.findItem(R.id.icon_search);
//        SearchView searchView = (SearchView) menuItem.getActionView();
//        searchView.setQueryHint("Type here to search");
//        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
//            @Override
//            public boolean onQueryTextSubmit(String query) {
//                return false;
//            }
//
//            @Override
//            public boolean onQueryTextChange(String newText) {
//                return false;
//            }
//        });
//        return super.onCreateOptionsMenu(menu);
//    }
}