package com.example.app02.ui.theme.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.app02.StudentViewModel

@Composable
fun StudentDetailScreen(studentViewModel: StudentViewModel,onNavigateList:()->Unit) {
    Column(Modifier.fillMaxWidth().padding(top = 40.dp, bottom = 20.dp)) {
        Text("Roll No: ${studentViewModel.student.rollNo}", Modifier.padding(10.dp))
        Text("Name: ${studentViewModel.student.name}",Modifier.padding(10.dp))
        Text("Marks: ${studentViewModel.student.marks}",Modifier.padding(10.dp))
        Button({onNavigateList()}, Modifier.align(Alignment.CenterHorizontally)) {Text("Back") }

    }
}