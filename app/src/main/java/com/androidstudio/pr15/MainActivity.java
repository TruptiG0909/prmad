package com.androidstudio.pr15;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.os.Vibrator;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtTimer;
    EditText etTime;
    Button btnStart, btnReset;

    CountDownTimer countDownTimer;
    long timeLeftInMillis;
    boolean isTimerRunning = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtTimer = findViewById(R.id.txtTimer);
        etTime = findViewById(R.id.etTime);
        btnStart = findViewById(R.id.btnStart);
        btnReset = findViewById(R.id.btnReset);

        // Default 10 seconds
        timeLeftInMillis = 10000;

        btnStart.setOnClickListener(v -> startTimer());
        btnReset.setOnClickListener(v -> resetTimer());
    }

    private void startTimer() {

        // Get user input
        if (!etTime.getText().toString().isEmpty()) {
            int inputSeconds = Integer.parseInt(etTime.getText().toString());
            timeLeftInMillis = inputSeconds * 1000;
        }

        btnStart.setEnabled(false); // Disable button

        countDownTimer = new CountDownTimer(timeLeftInMillis, 1000) {

            @Override
            public void onTick(long millisUntilFinished) {
                timeLeftInMillis = millisUntilFinished;
                txtTimer.setText(String.valueOf(millisUntilFinished / 1000));
            }

            @Override
            public void onFinish() {
                txtTimer.setText("Time's up!");
                btnStart.setEnabled(true);

                // Vibrate
                Vibrator vibrator = (Vibrator) getSystemService(VIBRATOR_SERVICE);
                if (vibrator != null) {
                    vibrator.vibrate(500);
                }

                Toast.makeText(MainActivity.this,
                        "Timer Finished!", Toast.LENGTH_SHORT).show();
            }
        }.start();

        isTimerRunning = true;
    }

    private void resetTimer() {

        if (countDownTimer != null) {
            countDownTimer.cancel();
        }

        txtTimer.setText("10");
        etTime.setText("");
        timeLeftInMillis = 10000;
        btnStart.setEnabled(true);
        isTimerRunning = false;
    }
}
