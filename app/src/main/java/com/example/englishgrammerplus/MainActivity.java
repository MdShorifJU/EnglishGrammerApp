package com.example.englishgrammerplus;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import android.widget.Button;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.material.appbar.MaterialToolbar;
import com.google.android.material.navigation.NavigationView;

public class MainActivity extends AppCompatActivity {
    DrawerLayout drawerLayout;
    MaterialToolbar materialToolbar;

    FrameLayout frameLayout;
    NavigationView navigationView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        Window window = getWindow();
        window.setStatusBarColor(ContextCompat.getColor(MainActivity.this, R.color.main_color2));
        window.setNavigationBarColor(ContextCompat.getColor(MainActivity.this, R.color.main_color));

        drawerLayout = findViewById(R.id.drawerLayout);
        materialToolbar = findViewById(R.id.materialToolbar);
        frameLayout = findViewById(R.id.frameLayout);
        navigationView = findViewById(R.id.navigationView);



        FragmentManager fragmentManager = getSupportFragmentManager();
        FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.frameLayout, new All_contents_here());
        fragmentTransaction.commit();


        // Drawer Toggle setup
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                MainActivity.this, drawerLayout, materialToolbar, R.string.drawer_open, R.string.drawer_close);
        drawerLayout.addDrawerListener(toggle);


        navigationView.setNavigationItemSelectedListener(new NavigationView.OnNavigationItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                int itemId = item.getItemId();
                if(itemId==R.id.aboutMe){

                    AboutDeveloper.lecture="https://dhakashoping.xyz/shorif.html";
                    drawerLayout.closeDrawer(GravityCompat.START);
                    FragmentManager fragmentManager = getSupportFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.replace(R.id.frameLayout, new AboutDeveloper());
                    fragmentTransaction.commit();

                } else if (itemId==R.id.home) {

                    drawerLayout.closeDrawer(GravityCompat.START);
                    FragmentManager fragmentManager = getSupportFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.replace(R.id.frameLayout, new All_contents_here());
                    fragmentTransaction.commit();

                } else if (itemId == R.id.privacy) {
                    AboutDeveloper.lecture="https://dhakashoping.xyz/privacy.html";
                    drawerLayout.closeDrawer(GravityCompat.START);
                    FragmentManager fragmentManager = getSupportFragmentManager();
                    FragmentTransaction fragmentTransaction = fragmentManager.beginTransaction();
                    fragmentTransaction.replace(R.id.frameLayout, new AboutDeveloper());
                    fragmentTransaction.commit();
                } else if (itemId == R.id.communicate) {
                    drawerLayout.closeDrawer(GravityCompat.START);
                    communicate_method();
                }
                return true;
            }
        });

    }

    private void communicate_method(){
        AlertDialog.Builder builder=new AlertDialog.Builder(MainActivity.this);
        View view=LayoutInflater.from(MainActivity.this).inflate(R.layout.whatsapp_email,null);
        builder.setView(view);
        AlertDialog dialog=builder.create();
        dialog.setCancelable(false);
        dialog.show();
        Button whatsApp = view.findViewById(R.id.whatsApp);
        Button gmail = view.findViewById(R.id.gmail);
        Button cancel = view.findViewById(R.id.cancel);
        cancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        whatsApp.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String number = "8801346658477";
                String url = "https://wa.me/" + number;

                Intent intent = new Intent(Intent.ACTION_VIEW);
                intent.setData(Uri.parse(url));
                startActivity(intent);
            }
        });

        gmail.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("message/rfc822");
                intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"20223656641shorif@juniv.edu"});
                intent.putExtra(Intent.EXTRA_SUBJECT, "Subject here");
                intent.putExtra(Intent.EXTRA_TEXT, "Write your message...");
                intent.setPackage("com.google.android.gm");

                startActivity(intent);
            }
        });
    }
}