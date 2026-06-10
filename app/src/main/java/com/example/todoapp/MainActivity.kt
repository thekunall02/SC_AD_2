package com.example.todoapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                TodoScreen()
            }
        }
    }
}

@Composable
fun TodoScreen() {

    var taskText by remember { mutableStateOf("") }
    val tasks = remember { mutableStateListOf<String>() }
    var editIndex by remember { mutableStateOf(-1) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Text(
            text = "My Tasks",
            style = MaterialTheme.typography.headlineMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = taskText,
            onValueChange = { taskText = it },
            label = { Text("Enter Task") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {

                if (taskText.isNotBlank()) {

                    if (editIndex >= 0) {
                        tasks[editIndex] = taskText
                        editIndex = -1
                    } else {
                        tasks.add(taskText)
                    }

                    taskText = ""
                }
            }
        ) {
            Text(
                if (editIndex >= 0)
                    "Update Task"
                else
                    "Add Task"
            )
        }

        Spacer(modifier = Modifier.height(20.dp))

        LazyColumn {

            itemsIndexed(tasks) { index, item ->

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                ) {

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),

                        horizontalArrangement =
                            Arrangement.SpaceBetween
                    ) {

                        Text(
                            text = item,
                            modifier = Modifier.weight(1f)
                        )

                        Row {

                            TextButton(
                                onClick = {
                                    taskText = item
                                    editIndex = index
                                }
                            ) {
                                Text("Edit")
                            }

                            TextButton(
                                onClick = {
                                    tasks.removeAt(index)

                                    if (editIndex == index) {
                                        editIndex = -1
                                    }
                                }
                            ) {
                                Text("Delete")
                            }
                        }
                    }
                }
            }
        }
    }
}