package com.androidstudio.pr22_que1234;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etId, etName, etEmail, etPhone;
    Button btnInsert, btnView, btnUpdate, btnDelete;
    DBHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = new DBHelper(this);

        etId = findViewById(R.id.etId);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);

        btnInsert = findViewById(R.id.btnInsert);
        btnView = findViewById(R.id.btnView);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        // Insert
        btnInsert.setOnClickListener(v -> {
            boolean inserted = db.insertData(
                    etName.getText().toString(),
                    etEmail.getText().toString(),
                    etPhone.getText().toString()
            );

            Toast.makeText(this,
                    inserted ? "Inserted Successfully" : "Insert Failed",
                    Toast.LENGTH_SHORT).show();
        });

        // View
        btnView.setOnClickListener(v -> {
            Cursor cursor = db.getData();
            StringBuilder data = new StringBuilder();

            while (cursor.moveToNext()) {
                data.append("ID: ").append(cursor.getInt(0)).append("\n");
                data.append("Name: ").append(cursor.getString(1)).append("\n");
                data.append("Email: ").append(cursor.getString(2)).append("\n");
                data.append("Phone: ").append(cursor.getString(3)).append("\n\n");
            }

            Toast.makeText(this, data.toString(), Toast.LENGTH_LONG).show();
        });

        // Update
        btnUpdate.setOnClickListener(v -> {
            boolean updated = db.updateData(
                    etId.getText().toString(),
                    etName.getText().toString()
            );

            Toast.makeText(this,
                    updated ? "Updated Successfully" : "Update Failed",
                    Toast.LENGTH_SHORT).show();
        });

        // Delete
        btnDelete.setOnClickListener(v -> {

            boolean deleted = db.deleteData(etId.getText().toString());

            if (deleted) {
                Toast.makeText(this, "Deleted Successfully", Toast.LENGTH_SHORT).show();

                // Clears all fields after delete
                etId.setText("");
                etName.setText("");
                etEmail.setText("");
                etPhone.setText("");

                etId.requestFocus();   // Optional: cursor back to ID field

            } else {
                Toast.makeText(this, "Delete Failed", Toast.LENGTH_SHORT).show();
            }
        });

    }
}
