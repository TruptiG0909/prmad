package com.androidstudio.practical6que4;

import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.view.WindowInsets;
import android.widget.RadioButton;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        RadioButton radioButton;
        RadioButton radioButton2;

        radioButton=findViewById(R.id.radioButton);
        radioButton2=findViewById(R.id.radioButton2);

        radioButton.setTextColor(Color.BLACK);
        radioButton2.setTextColor(Color.BLACK);

        radioButton.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() {
            @NonNull
            @Override
            public WindowInsets onApplyWindowInsets(@NonNull View v, @NonNull WindowInsets insets) {
                return null;

                if(checkedId==R.id.radioButton)
                {
                    radioButton.setTextColor(color.RED);
                }
                else
                {
                    radioButton2.setTextColor(color.RED);
                }
            }
        });
    }
}