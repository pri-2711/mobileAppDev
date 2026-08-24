package com.example.question5;


import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etMessage;
    Button btnSendExplicit, btnSendImplicit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etMessage = findViewById(R.id.etMessage);
        btnSendExplicit = findViewById(R.id.btnSendExplicit);
        btnSendImplicit = findViewById(R.id.btnSendImplicit);

        // Explicit Intent (directly calling SecondActivity)
        btnSendExplicit.setOnClickListener(v -> {
            String message = etMessage.getText().toString();
            Intent intent = new Intent(MainActivity.this, SecondActivity.class);
            intent.putExtra("message_key", message);
            startActivity(intent);
        });

        // Implicit Intent (uses intent filter with custom action)
        btnSendImplicit.setOnClickListener(v -> {
            String message = etMessage.getText().toString();
            Intent intent = new Intent("com.example.intentdemo.DISPLAY_MESSAGE");
            intent.putExtra("message_key", message);
            startActivity(intent);
        });
    }
}
