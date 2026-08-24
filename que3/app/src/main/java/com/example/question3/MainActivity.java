package com.example.question3;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    TextView tvDisplay;
    String currentInput = "";
    String operator = "";
    double firstNum = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvDisplay = findViewById(R.id.tvDisplay);

        int[] numberIds = {R.id.btn0, R.id.btn1, R.id.btn2, R.id.btn3, R.id.btn4, R.id.btn5, R.id.btn6, R.id.btn7, R.id.btn8, R.id.btn9};
        int[] operatorIds = {R.id.btnAdd, R.id.btnSub, R.id.btnMul, R.id.btnDiv};

        // Handle number clicks
        View.OnClickListener numberClickListener = v -> {
            Button b = (Button) v;
            currentInput += b.getText().toString();
            tvDisplay.setText(currentInput);
        };

        // Handle operator clicks
        View.OnClickListener operatorClickListener = v -> {
            Button b = (Button) v;
            operator = b.getText().toString();
            firstNum = Double.parseDouble(currentInput);
            currentInput = "";
            tvDisplay.setText(operator);
        };

        // Assign listeners
        for (int id : numberIds) findViewById(id).setOnClickListener(numberClickListener);
        for (int id : operatorIds) findViewById(id).setOnClickListener(operatorClickListener);

        // Equal button
        findViewById(R.id.btnEqual).setOnClickListener(v -> {
            double secondNum = Double.parseDouble(currentInput);
            double result = 0;

            switch (operator) {
                case "+": result = firstNum + secondNum; break;
                case "-": result = firstNum - secondNum; break;
                case "*": result = firstNum * secondNum; break;
                case "/": result = secondNum != 0 ? firstNum / secondNum : 0; break;
            }

            tvDisplay.setText(String.valueOf(result));
            currentInput = String.valueOf(result);
        });

        // Clear button
        findViewById(R.id.btnClear).setOnClickListener(v -> {
            currentInput = "";
            firstNum = 0;
            operator = "";
            tvDisplay.setText("0");
        });
    }
}
