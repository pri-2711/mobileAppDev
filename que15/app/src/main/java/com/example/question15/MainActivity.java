package com.example.question15;


import android.content.Intent;
import android.location.Address;
import android.location.Geocoder;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.io.IOException;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {

    EditText locationInput;
    Button btnLocate;
    TextView resultText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        locationInput = findViewById(R.id.locationInput);
        btnLocate = findViewById(R.id.btnLocate);
        resultText = findViewById(R.id.resultText);

        btnLocate.setOnClickListener(v -> {
            String location = locationInput.getText().toString().trim();
            if (!location.isEmpty()) {
                new FetchCoordinatesTask().execute(location);
            } else {
                Toast.makeText(this, "Enter a location!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    // AsyncTask to handle geocoding safely
    private class FetchCoordinatesTask extends AsyncTask<String, Void, double[]> {

        @Override
        protected double[] doInBackground(String... strings) {
            String location = strings[0];
            Geocoder geocoder = new Geocoder(MainActivity.this, Locale.getDefault());
            try {
                List<Address> addresses = geocoder.getFromLocationName(location, 1);
                if (addresses != null && !addresses.isEmpty()) {
                    double lat = addresses.get(0).getLatitude();
                    double lon = addresses.get(0).getLongitude();
                    return new double[]{lat, lon};
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
            return null;
        }

        @Override
        protected void onPostExecute(double[] coordinates) {
            if (coordinates != null) {
                double latitude = coordinates[0];
                double longitude = coordinates[1];

                resultText.setText("Latitude: " + latitude + "\nLongitude: " + longitude);

                // Open in Street View
                Uri gmmIntentUri = Uri.parse("google.streetview:cbll=" + latitude + "," + longitude);
                Intent mapIntent = new Intent(Intent.ACTION_VIEW, gmmIntentUri);
                mapIntent.setPackage("com.google.android.apps.maps");
                startActivity(mapIntent);

            } else {
                Toast.makeText(MainActivity.this, "Location not found or network error", Toast.LENGTH_SHORT).show();
            }
        }
    }
}
