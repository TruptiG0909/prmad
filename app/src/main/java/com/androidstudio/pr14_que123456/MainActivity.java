package com.androidstudio.pr14_que123456;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    Spinner spinner;
    EditText input;
    Button convert;
    TextView result;

    String[] conversionTypes = {
            "Celsius to Fahrenheit",
            "Fahrenheit to Celsius",
            "Rupee to Dollar",
            "Dollar to Rupee",
            "Liters to Gallons",
            "Gallons to Liters"
    };

    double RUPEE_TO_DOLLAR = 0.012;   // Fixed exchange rate
    double LITER_TO_GALLON = 0.264;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinner = findViewById(R.id.spinnerConversion);
        input = findViewById(R.id.editInput);
        convert = findViewById(R.id.btnConvert);
        result = findViewById(R.id.textResult);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                conversionTypes
        );

        spinner.setAdapter(adapter);

        convert.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String value = input.getText().toString();

                if (value.isEmpty()) {
                    input.setError("Please enter a value");
                    return;
                }

                double number;

                try {
                    number = Double.parseDouble(value);
                } catch (Exception e) {
                    input.setError("Invalid number");
                    return;
                }

                int position = spinner.getSelectedItemPosition();
                double output = 0;

                switch (position) {

                    case 0: // Celsius to Fahrenheit
                        output = (number * 9/5) + 32;
                        result.setText(output + " °F");
                        break;

                    case 1: // Fahrenheit to Celsius
                        output = (number - 32) * 5/9;
                        result.setText(output + " °C");
                        break;

                    case 2: // Rupee to Dollar
                        output = number * RUPEE_TO_DOLLAR;
                        result.setText("$ " + output);
                        break;

                    case 3: // Dollar to Rupee
                        output = number / RUPEE_TO_DOLLAR;
                        result.setText("₹ " + output);
                        break;

                    case 4: // Liters to Gallons
                        output = number * LITER_TO_GALLON;
                        result.setText(output + " Gallons");
                        break;

                    case 5: // Gallons to Liters
                        output = number / LITER_TO_GALLON;
                        result.setText(output + " Liters");
                        break;
                }
            }
        });
    }
}
