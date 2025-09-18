package com.example.graduatesapp;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import java.util.ArrayList;
import java.util.List;

public class StudentsActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    DBHelper dbHelper;
    List<Student> studentList = new ArrayList<>();
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_students);

        recyclerView = findViewById(R.id.recyclerViewStudents);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        dbHelper = new DBHelper(this);
        adapter = new StudentAdapter(studentList);
        recyclerView.setAdapter(adapter);

        loadStudents();

        Button buttonAddStudent = findViewById(R.id.buttonAddStudent);
        buttonAddStudent.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(StudentsActivity.this, AddStudentActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        studentList.clear();
        loadStudents();
        adapter.notifyDataSetChanged();
    }

    private void loadStudents() {
        SQLiteDatabase db = dbHelper.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + DBHelper.TABLE_STUDENTS, null);

        if (cursor.moveToFirst()) {
            do {
                String name = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_STUDENT_NAME));
                String group = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GROUP));
                String program = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_PROGRAM));
                String curator = cursor.getString(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_CURATOR));
                int year = cursor.getInt(cursor.getColumnIndexOrThrow(DBHelper.COLUMN_GRAD_YEAR));

                studentList.add(new Student(name, group, program, curator, year));
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
    }
}
