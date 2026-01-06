package com.example.healthfitnesstrackingapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class WaterActivity extends AppCompatActivity {

    EditText et;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_water);
        et = findViewById(R.id.etWater);
    }

    public void saveWater(View v){
        int val = Integer.parseInt(et.getText().toString());
        SharedPreferences sp = getSharedPreferences("DATA", MODE_PRIVATE);
        sp.edit().putInt("water", val).apply();
        Toast.makeText(this,"Saved",Toast.LENGTH_SHORT).show();
    }
}
