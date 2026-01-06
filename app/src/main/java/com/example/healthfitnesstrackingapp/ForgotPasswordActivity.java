package com.example.healthfitnesstrackingapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_forgot_password);
    }

    public void reset(View v) {
        startActivity(new Intent(this, ResetPasswordActivity.class));
        finish();
    }
}
