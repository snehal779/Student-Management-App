package com.example.app02.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app02.StudentViewModel
import com.example.app02.data.Student
import com.example.app02.db.StudentDB
import com.example.app02.ui.theme.Typography


@Composable
fun StudentEditScreen(studentViewModel: StudentViewModel,onNavigateList:()->Unit){

    var name = rememberTextFieldState("")
    var marks = rememberTextFieldState("")

    Column(Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
        Text("Edit Student" , Modifier.fillMaxWidth().padding(top = 60.dp, bottom = 20.dp), textAlign = TextAlign.Center, color = Color(
            0xFF3384E7
        ), style = Typography.titleLarge, fontWeight = FontWeight.Bold
        )
        Text("Roll No: ${studentViewModel.student.rollNo}", Modifier.padding(13.dp))

        TextField(name, Modifier.fillMaxWidth().padding(15.dp), label = {Text("Name")}, placeholder = {Text(
            studentViewModel.student.name
        )},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),shape = RoundedCornerShape(8.dp))

        TextField(marks, Modifier.fillMaxWidth().padding(15.dp), label = {Text("Marks")},
            placeholder = {Text("${studentViewModel.student.marks}")},keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),shape = RoundedCornerShape(8.dp))

        Button({
            var student = Student(
                rollNo = studentViewModel.student.rollNo,
                name = name.text.toString(),
                marks = marks.text.toString().toDouble()
            )
            studentViewModel.updateStudent(student)
            onNavigateList()}, Modifier.align(Alignment.CenterHorizontally) ,colors = ButtonDefaults.buttonColors(Color(0xFF07670D))) { Text("Update")}

    }
}