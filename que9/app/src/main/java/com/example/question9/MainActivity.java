package com.example.question9;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName, etAge;
    Button btnAdd, btnUpdate, btnDelete, btnView;
    DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etAge = findViewById(R.id.etAge);
        btnAdd = findViewById(R.id.btnAdd);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);
        btnView = findViewById(R.id.btnView);

        btnAdd.setOnClickListener(v -> {
            boolean inserted = dbHelper.insertData(etName.getText().toString(), Integer.parseInt(etAge.getText().toString()));
            Toast.makeText(this, inserted ? "Record Added" : "Insert Failed", Toast.LENGTH_SHORT).show();
        });

        btnUpdate.setOnClickListener(v -> {
            boolean updated = dbHelper.updateData(Integer.parseInt(etId.getText().toString()), etName.getText().toString(), Integer.parseInt(etAge.getText().toString()));
            Toast.makeText(this, updated ? "Record Updated" : "Update Failed", Toast.LENGTH_SHORT).show();
        });

        btnDelete.setOnClickListener(v -> {
            boolean deleted = dbHelper.deleteData(Integer.parseInt(etId.getText().toString()));
            Toast.makeText(this, deleted ? "Record Deleted" : "Delete Failed", Toast.LENGTH_SHORT).show();
        });

        btnView.setOnClickListener(v -> {
            Cursor cursor = dbHelper.getAllData();
            if (cursor.getCount() == 0) {
                Toast.makeText(this, "No Records Found", Toast.LENGTH_SHORT).show();
                return;
            }

            StringBuilder sb = new StringBuilder();
            while (cursor.moveToNext()) {
                sb.append("ID: ").append(cursor.getInt(0)).append("\n");
                sb.append("Name: ").append(cursor.getString(1)).append("\n");
                sb.append("Age: ").append(cursor.getInt(2)).append("\n\n");
            }
            new AlertDialog.Builder(this)
                    .setTitle("All Records")
                    .setMessage(sb.toString())
                    .setPositiveButton("OK", null)
                    .show();
        });
    }
}
