package com.example.app02

import android.app.Application
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import com.example.app02.data.Student
import com.example.app02.db.StudentDB

class StudentViewModel(context: Application): AndroidViewModel(context) {
    var student = Student()
    var studentList = mutableStateOf<List<Student>>(emptyList())
    val studentDBHelper = StudentDB(context)

    init {
        getAllStudents()
    }
    fun getAllStudents(){
        studentList.value = studentDBHelper.selectAll()
    }

    fun insertStudent(student: Student){
        studentDBHelper.insertData(student)
        getAllStudents()
    }

    fun updateStudent(student: Student){
        studentDBHelper.updateData(student)
        getAllStudents()
    }

    fun deleteStudent(student: Student){
        studentDBHelper.deleteStudent(student)
        getAllStudents()
    }
}