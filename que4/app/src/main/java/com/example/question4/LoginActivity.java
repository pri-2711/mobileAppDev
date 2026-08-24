package com.example.question4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;

public class LoginActivity extends AppCompatActivity {

    EditText etLoginName, etLoginPassword;
    Button btnLoginSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        etLoginName = findViewById(R.id.etLoginName);
        etLoginPassword = findViewById(R.id.etLoginPassword);
        btnLoginSubmit = findViewById(R.id.btnLoginSubmit);

        btnLoginSubmit.setOnClickListener(v -> {
            String inputName = etLoginName.getText().toString().trim();
            String inputPassword = etLoginPassword.getText().toString().trim();

            if (inputName.isEmpty() || inputPassword.isEmpty()) {
                Toast.makeText(this, "Please enter both name and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // Retrieve stored registration credentials
            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            String savedName = prefs.getString("name", "");
            String savedPassword = prefs.getString("password", "");

            // Compare entered credentials with saved ones
            if (inputName.equals(savedName) && inputPassword.equals(savedPassword)) {
                Toast.makeText(this, "Login Successful!", Toast.LENGTH_SHORT).show();

                // ✅ Save login state in SharedPreferences
                SharedPreferences.Editor editor = prefs.edit();
                editor.putBoolean("isLoggedIn", true);
                editor.putString("loggedUser", inputName);
                editor.apply();

                // Redirect to DisplayActivity
                Intent intent = new Intent(LoginActivity.this, DisplayActivity.class);
                startActivity(intent);
                finish(); // optional: prevents going back to login screen
            } else {
                Toast.makeText(this, "Invalid credentials! Please register first.", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
