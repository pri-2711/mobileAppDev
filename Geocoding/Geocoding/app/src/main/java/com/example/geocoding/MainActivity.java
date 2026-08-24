package com.example.geocoding;

import android.location.Address;
import android.location.Geocoder;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    EditText editAddress;
    Button btnLocate;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editAddress = findViewById(R.id.editAddress);
        btnLocate = findViewById(R.id.btnLocate);
        textResult = findViewById(R.id.textResult);

        btnLocate.setOnClickListener(v -> {
            String addressText = editAddress.getText().toString().trim();
            if (addressText.isEmpty()) {
                Toast.makeText(this, "Enter an address!", Toast.LENGTH_SHORT).show();
                return;
            }
            try {
                Geocoder geocoder = new Geocoder(this, Locale.getDefault());
                List<Address> addresses = geocoder.getFromLocationName(addressText, 1);
                if (addresses == null || addresses.size() == 0) {
                    textResult.setText("Location not found.");
                    return;
                }
                Address address = addresses.get(0);
                double lat = address.getLatitude();
                double lng = address.getLongitude();
                textResult.setText("Latitude: " + lat + "\nLongitude: " + lng);
            } catch (Exception e) {
                textResult.setText("Geocoding failed: " + e.getMessage());
            }
        });
    }
}
