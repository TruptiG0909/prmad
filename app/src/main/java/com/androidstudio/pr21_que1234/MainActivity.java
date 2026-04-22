package com.androidstudio.pr21_que1234;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    BroadcastReceiver airplaneReceiver;
    AudioManager audioManager;
    Button btnSilent, btnNormal;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnSilent = findViewById(R.id.btnSilent);
        btnNormal = findViewById(R.id.btnNormal);

        audioManager = (AudioManager) getSystemService(Context.AUDIO_SERVICE);

        // Silent Mode Button
        btnSilent.setOnClickListener(v -> {
            audioManager.setRingerMode(AudioManager.RINGER_MODE_SILENT);
            Toast.makeText(this, "Silent Mode ON", Toast.LENGTH_SHORT).show();
        });

        // Normal Mode Button
        btnNormal.setOnClickListener(v -> {
            audioManager.setRingerMode(AudioManager.RINGER_MODE_NORMAL);
            Toast.makeText(this, "Normal Mode ON", Toast.LENGTH_SHORT).show();
        });

        // Broadcast Receiver
        airplaneReceiver = new BroadcastReceiver() {
            @Override
            public void onReceive(Context context, Intent intent) {

                boolean isOn = intent.getBooleanExtra("state", false);

                if (isOn) {
                    Toast.makeText(context,
                            "Airplane Mode ON",
                            Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(context,
                            "Airplane Mode OFF",
                            Toast.LENGTH_SHORT).show();
                }
            }
        };

        IntentFilter filter = new IntentFilter(Intent.ACTION_AIRPLANE_MODE_CHANGED);
        registerReceiver(airplaneReceiver, filter);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        unregisterReceiver(airplaneReceiver);
    }
}
