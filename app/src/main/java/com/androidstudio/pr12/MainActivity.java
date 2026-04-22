package com.androidstudio.pr12;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    TextView txtResult;

    String currentInput = "";
    double firstNumber = 0;
    double secondNumber = 0;
    String operator = "";
    boolean isOperatorPressed = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtResult = findViewById(R.id.txtResult);
    }

    public void onButtonClick(View view) {

        Button button = (Button) view;
        String value = button.getText().toString();

        // Numbers and decimal
        if (value.matches("[0-9.]")) {

            currentInput += value;

            if (operator.isEmpty()) {
                txtResult.setText(currentInput);
            } else {
                txtResult.setText(firstNumber + " " + operator + " " + currentInput);
            }
        }

        // Operators
        else if (value.matches("[+\\-*/]")) {

            if (!currentInput.isEmpty()) {
                firstNumber = Double.parseDouble(currentInput);
                operator = value;
                currentInput = "";
            }
        }

        // Equal
        else if (value.equals("=")) {

            if (!currentInput.isEmpty()) {

                secondNumber = Double.parseDouble(currentInput);
                double result = 0;

                try {
                    switch (operator) {
                        case "+":
                            result = firstNumber + secondNumber;
                            break;
                        case "-":
                            result = firstNumber - secondNumber;
                            break;
                        case "*":
                            result = firstNumber * secondNumber;
                            break;
                        case "/":
                            if (secondNumber == 0) {
                                txtResult.setText("Error: Divide by 0");
                                return;
                            }
                            result = firstNumber / secondNumber;
                            break;
                    }

                    txtResult.setText(
                            firstNumber + " " + operator + " " + secondNumber +
                                    "\n= " + result
                    );

                    currentInput = String.valueOf(result);
                    operator = "";

                } catch (Exception e) {
                    txtResult.setText("Invalid Input");
                }
            }
        }

        // Clear
        else if (value.equals("C")) {
            currentInput = "";
            firstNumber = 0;
            secondNumber = 0;
            operator = "";
            txtResult.setText("0");
        }
    }
}
