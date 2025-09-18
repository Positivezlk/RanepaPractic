package com.example.graduatesapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "college.db";
    private static final int DATABASE_VERSION = 2;


    // Таблица преподавателей (для авторизации)
    public static final String TABLE_TEACHERS = "teachers";
    public static final String COLUMN_TEACHER_ID = "id";
    public static final String COLUMN_TEACHER_LOGIN = "login";
    public static final String COLUMN_TEACHER_PASSWORD = "password";

    // Таблица студентов (выпускники)
    public static final String TABLE_STUDENTS = "students";
    public static final String COLUMN_STUDENT_ID = "id";
    public static final String COLUMN_STUDENT_NAME = "name";
    public static final String COLUMN_GROUP = "group_number";
    public static final String COLUMN_PROGRAM = "program";
    public static final String COLUMN_CURATOR = "curator";
    public static final String COLUMN_GRAD_YEAR = "grad_year";

    public DBHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Таблица преподавателей
        db.execSQL("CREATE TABLE " + TABLE_TEACHERS + " (" +
                COLUMN_TEACHER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_TEACHER_LOGIN + " TEXT, " +
                COLUMN_TEACHER_PASSWORD + " TEXT)");

        // Таблица студентов
        db.execSQL("CREATE TABLE " + TABLE_STUDENTS + " (" +
                COLUMN_STUDENT_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COLUMN_STUDENT_NAME + " TEXT, " +
                COLUMN_GROUP + " TEXT, " +
                COLUMN_PROGRAM + " TEXT, " +
                COLUMN_CURATOR + " TEXT, " +
                COLUMN_GRAD_YEAR + " INTEGER)");

        // Добавим тестового преподавателя
        db.execSQL("INSERT INTO " + TABLE_TEACHERS + " (" +
                COLUMN_TEACHER_LOGIN + ", " + COLUMN_TEACHER_PASSWORD +
                ") VALUES ('teacher', '1234')");

        // Добавим тестовых студентов
        db.execSQL("INSERT INTO " + TABLE_STUDENTS + " (" +
                COLUMN_STUDENT_NAME + ", " + COLUMN_GROUP + ", " +
                COLUMN_PROGRAM + ", " + COLUMN_CURATOR + ", " + COLUMN_GRAD_YEAR +
                ") VALUES ('Иванов Иван Иванович', '22ИСП4-09', 'Программирование', 'Хуссейн И.Д.', 2026)");

        db.execSQL("INSERT INTO " + TABLE_STUDENTS + " (" +
                COLUMN_STUDENT_NAME + ", " + COLUMN_GROUP + ", " +
                COLUMN_PROGRAM + ", " + COLUMN_CURATOR + ", " + COLUMN_GRAD_YEAR +
                ") VALUES ('Сидорова Анна Сергеевна', 'ДЭ-20', 'Экономика', 'Иванова И.И.', 2023)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_TEACHERS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_STUDENTS);
        onCreate(db);
    }
}
