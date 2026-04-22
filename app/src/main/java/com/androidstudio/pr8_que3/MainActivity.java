package com.androidstudio.pr8_que3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    RadioGroup radioGroupGender;
    Button btnLogin;
    CheckBox checkRemember;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        radioGroupGender = findViewById(R.id.radioGroupGender);
        btnLogin = findViewById(R.id.btnLogin);
        checkRemember = findViewById(R.id.checkRemember);

        btnLogin.setOnClickListener(v -> {
            int selectedId = radioGroupGender.getCheckedRadioButtonId();

            if (selectedId == -1) {
                Toast.makeText(MainActivity.this, "Please select gender", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton selectedRadioButton = findViewById(selectedId);
            String gender = selectedRadioButton.getText().toString();

            if (checkRemember.isChecked()) {
                Toast.makeText(MainActivity.this,
                        "Login Successful!\nGender: " + gender + "\nRemember Me is ON",
                        Toast.LENGTH_LONG).show();
            } else {
                Toast.makeText(MainActivity.this,
                        "Login Successful!\nGender: " + gender + "\nRemember Me is OFF",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}
