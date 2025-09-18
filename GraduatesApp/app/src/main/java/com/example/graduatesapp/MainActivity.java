package com.example.graduatesapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnViewStudents;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnViewStudents = findViewById(R.id.btnViewStudents);

        btnViewStudents.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, StudentsActivity.class);
            startActivity(intent);
        });
    }
}
