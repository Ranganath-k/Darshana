package com.android.darshana;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Vibrator;
import android.view.MenuItem;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import com.google.android.material.navigation.NavigationView;
import com.google.firebase.auth.FirebaseAuth;


public class HomeActivity extends AppCompatActivity implements NavigationView.OnNavigationItemSelectedListener {
    private DrawerLayout drawer;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        //Objects.requireNonNull(getSupportActionBar()).hide();
        setContentView(R.layout.activity_home);
        //getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Darshana");


        NavigationView navigationView = findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        drawer = findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(this, drawer, toolbar,
                R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        if (savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                    new TemplesFragment()).commit();
            navigationView.setCheckedItem(R.id.nav_temple);
        }
    }

    @Override
    public boolean onNavigationItemSelected(@NonNull MenuItem item) {
        switch (item.getItemId()) {
            case R.id.nav_profile:
                getSupportActionBar().setTitle("Profile");
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                        new ProfileFragment()).addToBackStack(null).commit();
                break;
            case R.id.nav_temple:
                getSupportActionBar().setTitle("Temples");
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                        new TemplesFragment()).addToBackStack(null).commit();
                break;
            case R.id.nav_ticket:
                getSupportActionBar().setTitle("Tickets");
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                        new TicketsFragment()).addToBackStack(null).commit();
                break;
            case R.id.nav_maps:
                getSupportActionBar().setTitle("Map");
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                        new MapFragment()).addToBackStack(null).commit();
                break;
            case R.id.nav_aboutus:
                getSupportActionBar().setTitle("AboutUs");
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                        new AboutusFragment()).addToBackStack(null).commit();
                break;
            case R.id.nav_feedback:
                getSupportActionBar().setTitle("Feedback");
                getSupportFragmentManager().beginTransaction().replace(R.id.nav_host_fragment,
                        new FeedbackFragment()).addToBackStack(null).commit();
                break;
            case R.id.nav_logout:
                FirebaseAuth.getInstance().signOut();
                openLoginActivity();
                finish();
                Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
                vibrator.vibrate(20);
                Toast.makeText(HomeActivity.this, "Successfully logged out!", Toast.LENGTH_SHORT).show();
                break;

        }

        drawer.closeDrawer(GravityCompat.START);
        return true;
    }
    @Override
    public void onBackPressed() {

        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);

        } else {
            super.onBackPressed();
        }
    }
    public void openLoginActivity(){
        Intent intent = new Intent(this, LoginActivity.class);
        startActivity(intent);
        Vibrator vibrator = (Vibrator) getSystemService(Context.VIBRATOR_SERVICE);
        vibrator.vibrate(15);
    }

}
