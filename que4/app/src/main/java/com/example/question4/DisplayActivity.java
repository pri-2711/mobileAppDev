package com.example.question4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.TextView;

public class DisplayActivity extends AppCompatActivity {

    TextView tvDetails;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_display);

        tvDetails = findViewById(R.id.tvDetails);

        SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);

        String details = "Name: " + prefs.getString("name", "") + "\n"
                + "Password: " + prefs.getString("password", "") + "\n"
                + "Gender: " + prefs.getString("gender", "") + "\n"
                + "Phone: " + prefs.getString("phone", "");

        tvDetails.setText(details);
    }
}
