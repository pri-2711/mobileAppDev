package com.example.question6;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.TextView;

public class DetailActivity extends AppCompatActivity {

    TextView tvName, tvDetail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detail);

        tvName = findViewById(R.id.tvName);
        tvDetail = findViewById(R.id.tvDetail);

        String name = getIntent().getStringExtra("itemName");
        String detail = getIntent().getStringExtra("itemDetail");

        tvName.setText(name);
        tvDetail.setText(detail);
    }
}
