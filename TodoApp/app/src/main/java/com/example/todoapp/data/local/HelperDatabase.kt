package com.example.todoapp.data.local

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class HelperDatabase(context: Context)
    : SQLiteOpenHelper(context, "todd.sqlite", null, 2) {

    override fun onCreate(db: SQLiteDatabase?) {
        db?.execSQL(
            """
            CREATE TABLE todds (
                todd_id INTEGER PRIMARY KEY AUTOINCREMENT,
                todd_name TEXT,
                todd_date TEXT,
                todd_category TEXT,
                todd_priority INTEGER
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(db: SQLiteDatabase?, oldVersion: Int, newVersion: Int) {
        db?.execSQL("DROP TABLE IF EXISTS todds")
        onCreate(db)
    }
}
