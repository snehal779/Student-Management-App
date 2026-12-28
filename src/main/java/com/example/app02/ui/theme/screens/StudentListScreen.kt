package com.example.app02.ui.theme.screens

import android.app.Notification
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.LinkAnnotation
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.app02.R
import com.example.app02.StudentViewModel
import com.example.app02.data.Student

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(studentViewModel: StudentViewModel,onNavigateAdd:()->Unit,onNavigateDetails:()->Unit,onNavigateEdit:()->Unit){

    var selectedStudent by remember { mutableStateOf<Student?>(null) }

    Scaffold(
        topBar = { TopAppBar(
            {Text("StudentApp", fontFamily = FontFamily.Cursive, fontWeight = FontWeight.ExtraBold, color = Color.White)},
            colors = TopAppBarDefaults.topAppBarColors(Color(0xFF3AB5E7)
                ),
            actions = { Icon(painterResource(R.drawable.add),null,
                Modifier.size(45.dp).padding(end = 15.dp)
                .clickable(true){onNavigateAdd()},
                tint = Color.White) }
            ) }
    ) {
        Column(Modifier.padding(it)) {
            LazyColumn() {
                items(studentViewModel.studentList.value){
                    student ->
                    Column(Modifier.fillMaxWidth().padding(12.dp).combinedClickable(true, onClick = {
                        studentViewModel.student.rollNo = student.rollNo
                        studentViewModel.student.name = student.name
                        studentViewModel.student.marks = student.marks
                        onNavigateDetails()
                    },
                        onLongClick = {
                            selectedStudent = student
                        })) {
                        Text("Roll No: ${student.rollNo}", Modifier.padding(5.dp))
                        Text("Name: ${student.name}",Modifier.padding(5.dp))
                        Box() {
                            DropdownMenu(
                                expanded = (selectedStudent == student),
                                onDismissRequest = { selectedStudent = null }
                            ) {
                                DropdownMenuItem({ Text("Edit") }, {
                                    selectedStudent = null
                                    studentViewModel.student.rollNo = student.rollNo
                                    studentViewModel.student.name = student.name
                                    studentViewModel.student.marks = student.marks
                                    onNavigateEdit()
                                })
                                DropdownMenuItem({ Text("Delete") },
                                    {
                                        selectedStudent = null
                                        studentViewModel.deleteStudent(student) 
                                    })
                            }
                        }
                    }
                    HorizontalDivider(Modifier.padding(horizontal = 10.dp),color = Color(0xFF4EB7EE))
                }
            }

        }
    }
}