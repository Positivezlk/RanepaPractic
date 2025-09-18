package com.example.graduatesapp;

import androidx.appcompat.app.AppCompatActivity;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class AddStudentActivity extends AppCompatActivity {

    EditText editTextName, editTextGroup, editTextProgram, editTextCurator, editTextGradYear;
    Button buttonSave;
    DBHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        editTextName = findViewById(R.id.editTextName);
        editTextGroup = findViewById(R.id.editTextGroup);
        editTextProgram = findViewById(R.id.editTextProgram);
        editTextCurator = findViewById(R.id.editTextCurator);
        editTextGradYear = findViewById(R.id.editTextGradYear);
        buttonSave = findViewById(R.id.buttonSaveStudent);

        dbHelper = new DBHelper(this);

        buttonSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveStudent();
            }
        });
    }

    private void saveStudent() {
        String name = editTextName.getText().toString().trim();
        String group = editTextGroup.getText().toString().trim();
        String program = editTextProgram.getText().toString().trim();
        String curator = editTextCurator.getText().toString().trim();
        String yearStr = editTextGradYear.getText().toString().trim();

        if (name.isEmpty() || group.isEmpty() || program.isEmpty() || curator.isEmpty() || yearStr.isEmpty()) {
            Toast.makeText(this, "Заполните все поля", Toast.LENGTH_SHORT).show();
            return;
        }

        int year;
        try {
            year = Integer.parseInt(yearStr);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Введите корректный год", Toast.LENGTH_SHORT).show();
            return;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(DBHelper.COLUMN_STUDENT_NAME, name);
        cv.put(DBHelper.COLUMN_GROUP, group);
        cv.put(DBHelper.COLUMN_PROGRAM, program);
        cv.put(DBHelper.COLUMN_CURATOR, curator);
        cv.put(DBHelper.COLUMN_GRAD_YEAR, year);

        long result = db.insert(DBHelper.TABLE_STUDENTS, null, cv);
        db.close();

        if (result != -1) {
            Toast.makeText(this, "Студент добавлен", Toast.LENGTH_SHORT).show();
            finish(); // закрываем активность и возвращаемся
        } else {
            Toast.makeText(this, "Ошибка при добавлении", Toast.LENGTH_SHORT).show();
        }
    }
}
