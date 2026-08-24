package com.example.question5;


import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class SecondActivity extends AppCompatActivity {

    TextView tvReceived;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_second);

        tvReceived = findViewById(R.id.tvReceived);

        // Retrieve the message sent via intent
        String message = getIntent().getStringExtra("message_key");
        tvReceived.setText("Received Message:\n" + message);
    }
}
