package com.androidstudio.pr19_que123;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnWebsite, btnDialer, btnNext;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnWebsite = findViewById(R.id.btnWebsite);
        btnDialer = findViewById(R.id.btnDialer);
        btnNext = findViewById(R.id.btnNext);

        // 🔹 Open Website (Implicit Intent)
        btnWebsite.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_VIEW,
                    Uri.parse("https://www.google.com"));
            startActivity(intent);
        });

        // 🔹 Open Dialer (Implicit Intent)
        btnDialer.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_DIAL,
                    Uri.parse("tel:9876543210"));
            startActivity(intent);
        });

        // 🔹 Pass Data (Explicit Intent)
        btnNext.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this,
                    SecondActivity.class);

            intent.putExtra("username", "Trupti");

            startActivity(intent);
        });
    }
}
