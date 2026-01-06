package com.example.healthfitnesstrackingapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class ProfileActivity extends AppCompatActivity {

    TextView tvUsername, tvSteps, tvWater;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_profile);

        // Bind views
        tvUsername = findViewById(R.id.tvUsername);
        tvSteps = findViewById(R.id.tvSteps);
        tvWater = findViewById(R.id.tvWater);

        // Get stored data
        SharedPreferences userSP = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        SharedPreferences dataSP = getSharedPreferences("DATA", MODE_PRIVATE);

        String username = userSP.getString("username", "N/A");
        int steps = dataSP.getInt("steps", 0);
        int water = dataSP.getInt("water", 0);

        // Set data on screen
        tvUsername.setText("Username: " + username);
        tvSteps.setText("Total Steps: " + steps);
        tvWater.setText("Water Intake: " + water + " ml");
    }
}
