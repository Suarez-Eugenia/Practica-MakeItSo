package com.example.clud

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.clud.model.Task
import com.example.clud.ui.screens.AddEditTaskScreen
import com.example.clud.ui.screens.TaskListScreen
import com.example.clud.ui.theme.CludTheme
import com.example.clud.viewmodel.TaskViewModel

class MainActivity : ComponentActivity() {
    private val viewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CludTheme {
                val navController = rememberNavController()
                var selectedTaskForEdit by remember { mutableStateOf<Task?>(null) }

                NavHost(
                    navController = navController,
                    startDestination = "taskList"
                ) {
                    composable("taskList") {
                        TaskListScreen(
                            viewModel = viewModel,
                            onAddTask = {
                                selectedTaskForEdit = null
                                navController.navigate("addEditTask")
                            },
                            onEditTask = { task ->
                                selectedTaskForEdit = task
                                navController.navigate("addEditTask")
                            }
                        )
                    }
                    composable("addEditTask") {
                        AddEditTaskScreen(
                            viewModel = viewModel,
                            taskToEdit = selectedTaskForEdit,
                            onNavigateBack = {
                                navController.popBackStack()
                            }
                        )
                    }
                }
            }
        }
    }
}
