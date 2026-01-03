package com.example.splashscreentask;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.preference.PreferenceManager;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    SharedPreferences sp;
    SharedPreferences.Editor editor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
//        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });
        sp = getSharedPreferences("Prefs", MODE_PRIVATE);
        boolean isLoggedIn = sp.getBoolean("logged_in", false);

        Intent intent;
        if (isLoggedIn){
            intent = new Intent(MainActivity.this, LoggedInActivity.class);
        }
        else {
            intent = new Intent(MainActivity.this, NotLoggedInActivity.class);
        }
        startActivity(intent);
        finish();

    }
}