package com.example.healthfitnesstrackingapp;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

public class WeeklyActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_weekly);

        // Link ListView with XML
        ListView listView = findViewById(R.id.listWeekly);

        // Last 7 days data
        String[] weeklyData = {
                "Day 1: Water 2000 ml | Steps 5000",
                "Day 2: Water 1800 ml | Steps 6000",
                "Day 3: Water 2200 ml | Steps 7000",
                "Day 4: Water 2000 ml | Steps 6500",
                "Day 5: Water 2100 ml | Steps 8000",
                "Day 6: Water 1900 ml | Steps 7500",
                "Day 7: Water 2300 ml | Steps 9000"
        };

        // Adapter
        ArrayAdapter<String> adapter =
                new ArrayAdapter<>(this,
                        android.R.layout.simple_list_item_1,
                        weeklyData);

        listView.setAdapter(adapter);
    }
}
