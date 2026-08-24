package com.example.question4;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.*;

public class RegisterActivity extends AppCompatActivity {

    EditText etName, etPassword, etPhone;
    RadioGroup rgGender;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        etName = findViewById(R.id.etName);
        etPassword = findViewById(R.id.etPassword);
        etPhone = findViewById(R.id.etPhone);
        rgGender = findViewById(R.id.rgGender);
        btnSubmit = findViewById(R.id.btnSubmit);

        btnSubmit.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String password = etPassword.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            int genderId = rgGender.getCheckedRadioButtonId();

            if (name.isEmpty() || password.isEmpty() || phone.isEmpty() || genderId == -1) {
                Toast.makeText(this, "Please fill all fields!", Toast.LENGTH_SHORT).show();
                return;
            }

            RadioButton rb = findViewById(genderId);
            String gender = rb.getText().toString();

            // Save to SharedPreferences
            SharedPreferences prefs = getSharedPreferences("UserPrefs", MODE_PRIVATE);
            prefs.edit()
                    .putString("name", name)
                    .putString("password", password)
                    .putString("gender", gender)
                    .putString("phone", phone)
                    .apply();

            // Go to DisplayActivity
            Intent intent = new Intent(RegisterActivity.this, DisplayActivity.class);
            startActivity(intent);
        });
    }
}
