package com.androidstudio.pr18;


import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class WelcomeActivity extends AppCompatActivity {

    TextView tvWelcome;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_welcome);

        tvWelcome = findViewById(R.id.tvWelcome);
        btnLogout = findViewById(R.id.btnLogout);

        // Receive username from LoginActivity
        String username = getIntent().getStringExtra("username");

        tvWelcome.setText("Welcome " + username);

        // Logout button click
        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(WelcomeActivity.this, LoginActivity.class);

            // Clear activity stack (Important!)
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);

            startActivity(intent);
        });
    }
}
