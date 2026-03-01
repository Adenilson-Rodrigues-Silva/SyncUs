package com.example.syncus.data.model

data class Task(
    val id: String = "",
    val title: String = "",
    val category: String = "Geral",
    val isCompleted: Boolean = false,
    val type: TaskType = TaskType.ONCE,
    val userId: String = "",
    val groupId: String? = null,
    val iconRes: String = "" // Placeholder for icon identification
)

enum class TaskType {
    HABIT, // Like "Drink water", "Study Kotlin"
    ONCE   // Like "Clean the house"
}
