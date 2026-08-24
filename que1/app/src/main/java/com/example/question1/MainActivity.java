package com.example.question1;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Optional: Set text dynamically
        TextView textView = findViewById(R.id.textView);
        textView.setText("Hello World from Android Studio!");
    }
}
