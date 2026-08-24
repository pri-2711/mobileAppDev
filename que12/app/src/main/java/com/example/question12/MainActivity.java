package com.example.question12;


import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.location.LocationManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

/**
 * Demonstrates checking WiFi, Bluetooth and GPS (location provider) states,
 * registering for simple broadcasts to detect changes, and opening settings.
 */
public class MainActivity extends AppCompatActivity {

    private static final int REQ_PERMISSIONS = 101;

    private TextView tvWifi, tvBluetooth, tvGps;
    private Button btnWifiSettings, btnBluetoothSettings, btnLocationSettings, btnRefresh;

    private WifiManager wifiManager;
    private BluetoothAdapter bluetoothAdapter;
    private LocationManager locationManager;

    private final BroadcastReceiver receiver = new BroadcastReceiver() {
        @Override
        public void onReceive(Context context, Intent intent) {
            // Handle Wi-Fi, Bluetooth and provider change broadcasts
            String action = intent.getAction();
            if (WifiManager.WIFI_STATE_CHANGED_ACTION.equals(action) ||
                    WifiManager.NETWORK_STATE_CHANGED_ACTION.equals(action)) {
                updateWifiState();
            } else if (BluetoothAdapter.ACTION_STATE_CHANGED.equals(action)) {
                updateBluetoothState();
            } else if (LocationManager.PROVIDERS_CHANGED_ACTION.equals(action)) {
                // GPS / providers changed
                updateGpsState();
            }
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWifi = findViewById(R.id.tvWifi);
        tvBluetooth = findViewById(R.id.tvBluetooth);
        tvGps = findViewById(R.id.tvGps);
        btnWifiSettings = findViewById(R.id.btnWifiSettings);
        btnBluetoothSettings = findViewById(R.id.btnBluetoothSettings);
        btnLocationSettings = findViewById(R.id.btnLocationSettings);
        btnRefresh = findViewById(R.id.btnRefresh);

        wifiManager = (WifiManager) getApplicationContext().getSystemService(Context.WIFI_SERVICE);
        bluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
        locationManager = (LocationManager) getSystemService(Context.LOCATION_SERVICE);

        btnWifiSettings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_WIFI_SETTINGS)));
        btnBluetoothSettings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_BLUETOOTH_SETTINGS)));
        btnLocationSettings.setOnClickListener(v -> startActivity(new Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS)));
        btnRefresh.setOnClickListener(v -> refreshAllStates());

        // Ask runtime permissions needed (location for some actions + bluetooth on Android 12+)
        ensurePermissionsThenInit();
    }

    private void ensurePermissionsThenInit() {
        // Build permission list
        // ACCESS_FINE_LOCATION is often required to access some Wi-Fi and location info; BLUETOOTH_CONNECT required on Android 12+
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
            // Android 12+
            String[] perms = new String[] {
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.BLUETOOTH_CONNECT // safe to request even if lower API (will be ignored)
            };
            requestMissingPermissions(perms);
        } else {
            // Pre-Android 12
            String[] perms = new String[] {
                    Manifest.permission.ACCESS_FINE_LOCATION
            };
            requestMissingPermissions(perms);
        }
    }

    private void requestMissingPermissions(String[] permissions) {
        boolean missing = false;
        for (String p : permissions) {
            if (ContextCompat.checkSelfPermission(this, p) != PackageManager.PERMISSION_GRANTED) {
                missing = true;
                break;
            }
        }
        if (missing) {
            ActivityCompat.requestPermissions(this, permissions, REQ_PERMISSIONS);
        } else {
            initAfterPermissions();
        }
    }

    private void initAfterPermissions() {
        // initial state update
        refreshAllStates();

        // register to listen for state changes
        IntentFilter filter = new IntentFilter();
        filter.addAction(WifiManager.WIFI_STATE_CHANGED_ACTION);
        filter.addAction(WifiManager.NETWORK_STATE_CHANGED_ACTION);
        filter.addAction(BluetoothAdapter.ACTION_STATE_CHANGED);
        filter.addAction(LocationManager.PROVIDERS_CHANGED_ACTION);
        registerReceiver(receiver, filter);
    }

    private void refreshAllStates() {
        updateWifiState();
        updateBluetoothState();
        updateGpsState();
    }

    // Wi-Fi state
    private void updateWifiState() {
        runOnUiThread(() -> {
            if (wifiManager == null) {
                tvWifi.setText("Wi-Fi: unavailable");
                return;
            }
            boolean enabled = wifiManager.isWifiEnabled();
            String text = "Wi-Fi: " + (enabled ? "Enabled" : "Disabled");
            // optionally display SSID (may require location permission and vary by API)
            try {
                if (enabled) {
                    // note: getConnectionInfo() may return masked SSID on newer Android versions without permissions
                    String ssid = wifiManager.getConnectionInfo().getSSID();
                    if (ssid != null && !ssid.isEmpty() && !ssid.equals("<unknown ssid>")) {
                        text += " (SSID: " + ssid + ")";
                    }
                }
            } catch (SecurityException ignored) { /* lacking permission to read SSID */ }
            tvWifi.setText(text);
        });
    }

    // Bluetooth state
    private void updateBluetoothState() {
        runOnUiThread(() -> {
            if (bluetoothAdapter == null) {
                tvBluetooth.setText("Bluetooth: not supported");
                return;
            }
            int state = bluetoothAdapter.getState();
            String s;
            switch (state) {
                case BluetoothAdapter.STATE_ON: s = "On"; break;
                case BluetoothAdapter.STATE_OFF: s = "Off"; break;
                case BluetoothAdapter.STATE_TURNING_ON: s = "Turning On"; break;
                case BluetoothAdapter.STATE_TURNING_OFF: s = "Turning Off"; break;
                default: s = "Unknown";
            }
            tvBluetooth.setText("Bluetooth: " + s);
        });
    }

    // GPS / location provider state
    private void updateGpsState() {
        runOnUiThread(() -> {
            boolean gpsEnabled = false;
            try {
                gpsEnabled = locationManager.isProviderEnabled(LocationManager.GPS_PROVIDER);
            } catch (Exception ignored) { }
            tvGps.setText("GPS (Location Provider): " + (gpsEnabled ? "Enabled" : "Disabled"));
        });
    }

    // handle permission result
    @Override
    public void onRequestPermissionsResult(int requestCode,
                                           @NonNull String[] permissions,
                                           @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);
        if (requestCode == REQ_PERMISSIONS) {
            boolean ok = true;
            for (int r : grantResults) {
                if (r != PackageManager.PERMISSION_GRANTED) {
                    ok = false;
                    break;
                }
            }
            if (!ok) {
                Toast.makeText(this, "Permissions required to fully check states", Toast.LENGTH_SHORT).show();
            }
            initAfterPermissions();
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // unregister receiver if registered
        try {
            unregisterReceiver(receiver);
        } catch (IllegalArgumentException ignored) {}
    }
}
