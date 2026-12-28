package com.example.app02.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app02.StudentViewModel
import com.example.app02.ui.theme.Typography

@Composable
fun StudentDetailScreen(studentViewModel: StudentViewModel,onNavigateList:()->Unit) {
    Column(Modifier.fillMaxWidth().padding(bottom = 20.dp)) {
        Text("Student Details", Modifier.fillMaxWidth().padding(top = 60.dp, bottom = 20.dp), textAlign = TextAlign.Center, color = Color(
            0xFF3384E7), style = Typography.titleLarge, fontWeight = FontWeight.Bold
        )
        Text("Roll No: ${studentViewModel.student.rollNo}", Modifier.padding(10.dp))
        Text("Name: ${studentViewModel.student.name}",Modifier.padding(10.dp))
        Text("Marks: ${studentViewModel.student.marks}",Modifier.padding(10.dp))
        Button({onNavigateList()}, Modifier.align(Alignment.CenterHorizontally), colors = ButtonDefaults.buttonColors(Color(0xFF2660C7))) {Text("Back") }

    }
}