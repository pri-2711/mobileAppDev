package com.example.question6;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    String[] items = {"Laptop", "Smartphone", "Headphones"};
    String[] details = {
            "Laptop - High performance device for programming and multitasking.",
            "Smartphone - Pocket-sized computer for communication and apps.",
            "Headphones - Device used for private listening with high-quality sound."
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                items
        );

        listView.setAdapter(adapter);

        listView.setOnItemClickListener((adapterView, view, position, id) -> {
            Intent intent = new Intent(MainActivity.this, DetailActivity.class);
            intent.putExtra("itemName", items[position]);
            intent.putExtra("itemDetail", details[position]);
            startActivity(intent);
        });
    }
}
