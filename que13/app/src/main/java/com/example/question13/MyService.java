package com.example.question13;

import android.app.Service;
import android.content.Intent;
import android.os.Handler;
import android.os.IBinder;
import android.widget.Toast;

public class MyService extends Service {

    Handler handler = new Handler();
    Runnable runnable;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        Toast.makeText(this, "Service Started", Toast.LENGTH_SHORT).show();

        runnable = new Runnable() {
            @Override
            public void run() {
                Toast.makeText(getApplicationContext(), "Service is running...", Toast.LENGTH_SHORT).show();
                handler.postDelayed(this, 5000); // every 5 seconds
            }
        };
        handler.post(runnable);

        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(runnable);
        Toast.makeText(this, "Service Stopped", Toast.LENGTH_SHORT).show();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null; // not using binding here
    }
}
