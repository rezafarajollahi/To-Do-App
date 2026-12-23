package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todoapp.ui.TodoScreen
import com.example.todoapp.ui.theme.ToDoAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        val app = application as TodoApplication

        setContent {
            val todoViewModel: TodoViewModel = viewModel(
                factory = TodoViewModel.factory(app.repository, app.settingsDataStore)
            )
            val isDarkTheme by todoViewModel.isDarkTheme.collectAsStateWithLifecycle()

            ToDoAppTheme(darkTheme = isDarkTheme) {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    TodoScreen(
                        viewModel = todoViewModel,
                        onToggleTheme = { todoViewModel.setDarkTheme(!isDarkTheme) }
                    )
                }
            }
        }
    }
}
