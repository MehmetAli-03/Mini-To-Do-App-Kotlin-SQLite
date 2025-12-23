package com.example.todoapp.data.local

import android.content.ContentValues
import com.example.todoapp.data.local.model.Todd

class ToddsDao {

    fun AllTodd(hp: HelperDatabase): ArrayList<Todd> {
        val db = hp.readableDatabase
        val ToddListesi = ArrayList<Todd>()

        val c = db.rawQuery("SELECT * FROM todds", null)

        while (c.moveToNext()) {
            val tod = Todd(
                c.getInt(c.getColumnIndexOrThrow("todd_id")),
                c.getString(c.getColumnIndexOrThrow("todd_name")),
                c.getString(c.getColumnIndexOrThrow("todd_date")),
                c.getString(c.getColumnIndexOrThrow("todd_category")),
                c.getInt(c.getColumnIndexOrThrow("todd_priority"))
            )
            ToddListesi.add(tod)
        }

        c.close()
        db.close()

        return ToddListesi
    }



    fun DeleteTodd(hp: HelperDatabase, todd_id:Int) {
       val db=hp.writableDatabase

        db.delete("todds","todd_id=?", arrayOf(todd_id.toString()))
        db.close()
    }

    fun AddTodd(
        hp: HelperDatabase,
        todd_name: String,
        todd_date: String,
        todd_category: String,
        todd_priority: Int
    ) {
        val db = hp.writableDatabase

        val values = ContentValues()
        values.put("todd_name", todd_name)
        values.put("todd_date", todd_date)
        values.put("todd_category", todd_category)
        values.put("todd_priority", todd_priority)

        db.insertOrThrow("todds", null, values)
        db.close()
    }

    fun AllToddByCategory(
        hp: HelperDatabase,
        category: String
    ): ArrayList<Todd> {

        val db = hp.readableDatabase
        val list = ArrayList<Todd>()

        val c = db.rawQuery(
            "SELECT * FROM todds WHERE todd_category = ?",
            arrayOf(category)
        )

        while (c.moveToNext()) {
            val tod = Todd(
                c.getInt(c.getColumnIndexOrThrow("todd_id")),
                c.getString(c.getColumnIndexOrThrow("todd_name")),
                c.getString(c.getColumnIndexOrThrow("todd_date")),
                c.getString(c.getColumnIndexOrThrow("todd_category")),
                c.getInt(c.getColumnIndexOrThrow("todd_priority"))
            )
            list.add(tod)
        }

        c.close()
        db.close()
        return list
    }



}