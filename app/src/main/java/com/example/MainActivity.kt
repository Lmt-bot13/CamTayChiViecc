package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.TaskDatabase
import com.example.data.TaskRepository
import com.example.ui.SoViecRoute
import com.example.ui.TaskViewModel
import com.example.ui.theme.SoViecTheme

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge(
      statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT),
      navigationBarStyle = SystemBarStyle.auto(Color.TRANSPARENT, Color.TRANSPARENT),
    )

    val database = TaskDatabase.getDatabase(applicationContext)
    val repository = TaskRepository(database.taskDao())
    val factory = TaskViewModel.Factory(repository)

    setContent {
      SoViecTheme {
        val taskViewModel: TaskViewModel = viewModel(factory = factory)
        SoViecRoute(viewModel = taskViewModel)
      }
    }
  }
}
