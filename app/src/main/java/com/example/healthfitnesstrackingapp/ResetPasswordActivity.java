package com.example.healthfitnesstrackingapp;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ResetPasswordActivity extends AppCompatActivity {

    EditText etNew;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_reset_password);

        etNew = findViewById(R.id.etNewPass);
    }

    public void update(View v) {
        SharedPreferences sp = getSharedPreferences("USER_DATA", MODE_PRIVATE);
        sp.edit().putString("password", etNew.getText().toString()).apply();

        Toast.makeText(this, "Password Updated", Toast.LENGTH_SHORT).show();
        finish();
    }
}
