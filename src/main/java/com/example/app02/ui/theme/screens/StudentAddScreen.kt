package com.example.app02.ui.theme.screens

import android.graphics.fonts.Font
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import com.example.app02.StudentViewModel
import com.example.app02.data.Student
import com.example.app02.ui.theme.Typography
import org.intellij.lang.annotations.JdkConstants
import kotlin.io.encoding.Base64
import kotlin.random.Random


@Composable
fun StudentAddScreen(studentViewModel: StudentViewModel,onNavigatelist:()->Unit) {
    var rollNo = rememberTextFieldState("")
    var name = rememberTextFieldState("")
    var marks = rememberTextFieldState("")

    Column(Modifier.fillMaxWidth()) {
        Text("Add Student", Modifier.fillMaxWidth().padding(top = 60.dp, bottom = 20.dp), textAlign = TextAlign.Center, color = Color(
            0xFF3384E7), style = Typography.titleLarge, fontWeight = FontWeight.Bold
        )
        TextField(name, Modifier.fillMaxWidth().padding(15.dp), label = {Text("Name")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Text),shape = RoundedCornerShape(8.dp))

        TextField(marks, Modifier.fillMaxWidth().padding(15.dp), label = {Text("Marks")},
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),shape = RoundedCornerShape(8.dp))

        Button({
            val student = Student(name = name.text.toString() ,
                marks = marks.text.toString().toDouble())
            studentViewModel.insertStudent(student)
            onNavigatelist()
        }, Modifier.align(Alignment.CenterHorizontally) ,colors = ButtonDefaults.buttonColors(Color(
            0xFF2660C7
        )
        )) { Text("save")}
    }
}