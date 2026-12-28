package com.example.app02.db

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper
import com.example.app02.data.Student

class StudentDB(context: Context): SQLiteOpenHelper(context,"cpmc_db",null,1) {
    override fun onCreate(db: SQLiteDatabase?) {
        println("Inside on create")
        val sql = "CREATE TABLE students(roll_no INTEGER PRIMARY KEY AUTOINCREMENT,name TEXT,marks DOUBLE)"
        db?.execSQL(sql)
    }

    fun insertData(student: Student){
        val values = ContentValues()
        values.put("name",student.name)
        values.put("marks",student.marks)

        writableDatabase.insert("students",null,values)
    }

    fun updateData(student: Student){
        val values = ContentValues()
        values.put("name",student.name)
        values.put("marks",student.marks)

        writableDatabase.update("students",values,"roll_no = ?",arrayOf("${student.rollNo}"))
    }

    fun selectAll(): List<Student>{
        val cursor = readableDatabase.query("students",null,null,null,null,null,null)
        val stdList = mutableListOf<Student>()
        while (cursor.moveToNext()){
            val std = Student(
                cursor.getInt(0),
                cursor.getString(1),
                cursor.getDouble(2)
            )
            stdList.add(std)
        }
        return stdList
    }

    fun deleteStudent(student: Student){
        writableDatabase.delete("students","roll_no=?",arrayOf("${student.rollNo}"))
    }

    override fun onUpgrade(
        db: SQLiteDatabase?,
        oldVersion: Int,
        newVersion: Int
    ) {
        TODO("Not yet implemented")
    }
}