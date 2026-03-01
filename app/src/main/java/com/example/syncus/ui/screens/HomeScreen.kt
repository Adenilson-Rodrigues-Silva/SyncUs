package com.example.syncus.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.syncus.data.model.Task
import com.example.syncus.data.model.TaskType
import com.example.syncus.ui.components.ProgressCircle
import com.example.syncus.ui.components.TaskCard
import com.example.syncus.ui.theme.BackgroundDark
import com.example.syncus.ui.theme.PrimaryTeal
import com.example.syncus.ui.theme.TextGray
import com.example.syncus.ui.theme.TextWhite

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(onAddTask: () -> Unit) {
    var tasks by remember { mutableStateOf(listOf(
        Task(id = "1", title = "Beber 3L de Água", category = "Água", type = TaskType.HABIT, isCompleted = true),
        Task(id = "2", title = "Fazer Exercício (30 min)", category = "Exercício", type = TaskType.HABIT, isCompleted = true),
        Task(id = "3", title = "Estudar Italiano", category = "Estudo", type = TaskType.HABIT),
        Task(id = "4", title = "Estudar Kotlin", category = "Estudo", type = TaskType.HABIT),
        Task(id = "5", title = "Faxina Rápida", category = "Casa", type = TaskType.ONCE, isCompleted = true),
        Task(id = "6", title = "Faxina Pesada", category = "Casa", type = TaskType.ONCE, isCompleted = true)
    )) }

    val completedCount = tasks.count { it.isCompleted }
    val progress = if (tasks.isNotEmpty()) completedCount.toFloat() / tasks.size else 0f

    Box(modifier = Modifier.fillMaxSize().background(BackgroundDark)) {
        Scaffold(
            containerColor = Color.Transparent,
            floatingActionButton = {
                FloatingActionButton(
                    onClick = onAddTask,
                    containerColor = PrimaryTeal,
                    contentColor = Color.Black,
                    shape = CircleShape
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Adicionar Tarefa")
                }
            },
            floatingActionButtonPosition = FabPosition.Center
        ) { padding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Spacer(modifier = Modifier.height(40.dp))
                
                ProgressCircle(progress = progress)

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Sua Força de Hoje",
                    style = MaterialTheme.typography.headlineSmall.copy(
                        color = TextWhite,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = "Mantenha a Ofensiva! 💪",
                    style = MaterialTheme.typography.bodyMedium.copy(color = TextGray)
                )

                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = { /* TODO */ },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Transparent),
                    contentPadding = PaddingValues(),
                    shape = RoundedCornerShape(8.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .background(
                            brush = Brush.horizontalGradient(
                                colors = listOf(Color(0xFF8B5CF6), Color(0xFF2DD4BF))
                            ),
                            shape = RoundedCornerShape(8.dp)
                        )
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.DateRange, contentDescription = null, tint = Color.White)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("SEMANA DO DEV", color = Color.White, fontWeight = FontWeight.Bold)
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(bottom = 80.dp)
                ) {
                    items(tasks) { task ->
                        TaskCard(
                            task = task,
                            onCheckedChange = { isChecked ->
                                tasks = tasks.map { 
                                    if (it.id == task.id) it.copy(isCompleted = isChecked) else it 
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
