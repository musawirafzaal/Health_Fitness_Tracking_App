package com.example.healthfitnesstrackingapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText etUser, etPass;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_login);

        etUser = findViewById(R.id.etUser);
        etPass = findViewById(R.id.etPass);
    }

    public void doLogin(View v) {
        SharedPreferences sp = getSharedPreferences("USER_DATA", MODE_PRIVATE);

        String savedUser = sp.getString("username", "");
        String savedPass = sp.getString("password", "");

        String user = etUser.getText().toString().trim();
        String pass = etPass.getText().toString().trim();

        if (user.equals(savedUser) && pass.equals(savedPass)) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
        } else {
            Toast.makeText(this, "Invalid Login", Toast.LENGTH_SHORT).show();
        }
    }

    public void openRegister(View v) {
        startActivity(new Intent(this, RegisterActivity.class));
    }

    public void openForgot(View v) {
        startActivity(new Intent(this, ForgotPasswordActivity.class));
    }
}
