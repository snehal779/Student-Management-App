package com.example.app02

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHost
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.app02.ui.theme.App02Theme
import com.example.app02.ui.theme.screens.StudentAddScreen
import com.example.app02.ui.theme.screens.StudentDetailScreen
import com.example.app02.ui.theme.screens.StudentEditScreen
import com.example.app02.ui.theme.screens.StudentListScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            App()
        }
    }
}
@Composable
fun App(){
    val studentViewModel: StudentViewModel = viewModel()
    val navController = rememberNavController()
    NavHost(navController,"list") {

        composable("list"){
            StudentListScreen(studentViewModel,
                { navController.navigate("add") },
                {navController.navigate("details")},
                {navController.navigate("edit")})
        }

        composable("add"){
            StudentAddScreen(studentViewModel,{
                navController.popBackStack()
            })
        }

        composable("details"){
            StudentDetailScreen(studentViewModel,{
                navController.popBackStack()
            })
        }

        composable("edit"){
            StudentEditScreen(studentViewModel,{navController.popBackStack()})
        }
    }

}
