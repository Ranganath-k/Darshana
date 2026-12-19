package com.android.darshana;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import java.util.Objects;

public class MainActivity extends AppCompatActivity {
private static int splash_time=3000;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_main);
        new Handler().postDelayed(new Runnable() {
            @Override
            public void run() {
         Intent login=new Intent(MainActivity.this,LoginActivity.class);
         startActivity(login);
         finish();
            }
        },splash_time);
    }

}