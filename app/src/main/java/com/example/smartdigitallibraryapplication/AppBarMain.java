package com.example.smartdigitallibraryapplication;

import android.app.SearchManager;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;


public class AppBarMain extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {

    DrawerLayout drawerLayout;

    @RequiresApi(api = Build.VERSION_CODES.LOLLIPOP)
    @Override
    public void setContentView(View view) {
        drawerLayout = (DrawerLayout)getLayoutInflater().inflate(R.layout.activity_app_bar_main,null);
        FrameLayout frameLayout = drawerLayout.findViewById(R.id.frame_layout);
        frameLayout.addView(view);
        super.setContentView(drawerLayout);

        Toolbar toolbar = drawerLayout.findViewById(R.id.toolBar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayShowTitleEnabled(false);

        getSupportActionBar().setDisplayShowCustomEnabled(true);
        LayoutInflater inflater = (LayoutInflater) this.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
        View view1 = inflater.inflate(R.layout.custom_image,null);
        getSupportActionBar().setCustomView(view1);

        NavigationView navigationView = drawerLayout.findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this,drawerLayout,toolbar,R.string.navigation_drawer_open,R.string.navigation_drawer_close);
        drawerLayout.addDrawerListener(toggle);
        toggle.syncState();
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        drawerLayout.closeDrawer(GravityCompat.START);
        switch (item.getItemId()){
            case R.id.save:
                startActivity(new Intent(this,Save.class));
                overridePendingTransition(0,0);
                break;
            case R.id.upload:
                startActivity(new Intent(this,Upload_Document.class));
                overridePendingTransition(0,0);
                break;
            case R.id.purchase:
                startActivity(new Intent(this,Purchase.class));
                overridePendingTransition(0,0);
                break;
            case R.id.phone:
                startActivity(new Intent(this,Contact_Us.class));
                overridePendingTransition(0,0);
                break;
            case R.id.setting:
                startActivity(new Intent(this,Setting.class));
                overridePendingTransition(0,0);
                break;
            case R.id.signout:
                startActivity(new Intent(this,FirstPage.class));
                Toast.makeText(AppBarMain.this,"Sign out successful",Toast.LENGTH_LONG).show();
                overridePendingTransition(0,0);
                break;
        }
        return false;
    }

    protected void allocateActivityTitle(String titleString){
        if(getSupportActionBar() != null){
            getSupportActionBar().setTitle(titleString);
        }
    }

    @Override
    public boolean onCreateOptionsMenu(@NonNull Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu_toolbar,menu);

        MenuItem.OnActionExpandListener onActionExpandListener = new MenuItem.OnActionExpandListener() {
            @Override
            public boolean onMenuItemActionExpand(MenuItem item) {
                Intent intent = new Intent(AppBarMain.this,SearchBar.class);
                startActivity(intent);
                Toast.makeText(AppBarMain.this,"Search is Expanded",Toast.LENGTH_LONG).show();
                return false;
            }

            @Override
            public boolean onMenuItemActionCollapse(MenuItem item) {
                Intent intent = new Intent(AppBarMain.this,SearchBar.class);
                startActivity(intent);
                Toast.makeText(AppBarMain.this,"Search is Collapse",Toast.LENGTH_LONG).show();
                return false;
            }
        };
        menu.findItem(R.id.icon_search).setOnActionExpandListener(onActionExpandListener);
        SearchManager searchManager =
                (SearchManager) getSystemService(Context.SEARCH_SERVICE);
        SearchView searchView =
                (SearchView) menu.findItem(R.id.icon_search).getActionView();
        searchView.setSearchableInfo(
                searchManager.getSearchableInfo(getComponentName()));
        searchView.setQueryHint("Search books here...");
        return true;
    }
}