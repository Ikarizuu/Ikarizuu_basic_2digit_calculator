package com.example.ikarizuu_basic_2digit_calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText firstNumberEditText;
    private EditText secondNumberEditText;
    private TextView resultTextView;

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

        firstNumberEditText = findViewById(R.id.my1stnum);
        secondNumberEditText = findViewById(R.id.my2ndnum);
        resultTextView = findViewById(R.id.myResult);

    }

    //GETS STRINGS + CONVERTS TO DOUBLE
    private double[] getNumbers() {
        String firstNumStr = firstNumberEditText.getText().toString();
        String secondNumStr = secondNumberEditText.getText().toString();

        if (firstNumStr.isEmpty() || secondNumStr.isEmpty()) {
            Toast.makeText(this, "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return null;
        }

        try {
            double num1 = Double.parseDouble(firstNumStr);
            double num2 = Double.parseDouble(secondNumStr);
            return new double[]{num1, num2};
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers", Toast.LENGTH_SHORT).show();
            return null;
        }
    }

    //ADDITION
    public void onClickAdd(View view){
        double[] numbers = getNumbers();
        if (numbers != null) {
            double result = numbers[0] + numbers[1];
            resultTextView.setText(String.valueOf(result));
        }
    }

    //SUBSTRACTION
    public void onClickSubstract(View view){
        double[] numbers = getNumbers();
        if (numbers != null) {
            double result = numbers[0] - numbers[1];
            resultTextView.setText(String.valueOf(result));
        }
    }

    //DIVISION
    public void onClickDivide(View view){
        double[] numbers = getNumbers();
        if (numbers != null) {
            if (numbers[1] == 0) {
                Toast.makeText(this, "Cannot divide by zero", Toast.LENGTH_SHORT).show();
                resultTextView.setText("Error");
            } else {
                double result = numbers[0] / numbers[1];
                resultTextView.setText(String.valueOf(result));
            }
        }
    }

    //MULTIPLICATION
    public void onClickMultiply(View view){
        double[] numbers = getNumbers();
        if (numbers != null) {
            double result = numbers[0] * numbers[1];
            resultTextView.setText(String.valueOf(result));
        }
    }
}