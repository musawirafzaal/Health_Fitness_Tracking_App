package com.example.healthfitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
    }

    public void openWater(View v){ startActivity(new Intent(this, WaterActivity.class)); }
    public void openSteps(View v){ startActivity(new Intent(this, StepsActivity.class)); }
    public void openWeekly(View v){ startActivity(new Intent(this, WeeklyActivity.class)); }
    public void openProfile(View v){ startActivity(new Intent(this, ProfileActivity.class)); }
}
