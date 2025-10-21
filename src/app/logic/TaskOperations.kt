package app.logic

import app.data.Task
import app.data.taskList
import app.data.taskIdCounter
import java.time.LocalDate

fun fetchTasks(filter: String): List<Task> = when (filter) {
    "Все" -> taskList
    "Активные" -> taskList.filter { !it.isCompleted }
    "Завершенные" -> taskList.filter { it.isCompleted }
    else -> emptyList()
}

fun findTaskById(id: Int): Task = taskList.first { it.id == id }

fun createTask(title: String, description: String, priority: String, dueDate: String, category: String) {
    taskList.add(
        Task(
            id = taskIdCounter++,
            title = title,
            description = description,
            priority = priority,
            dueDate = dueDate,
            isCompleted = false,
            category = category,
            createdAt = LocalDate.now().toString()
        )
    )
}

fun completeTask(id: Int) {
    findTaskById(id).isCompleted = true
}

fun modifyTask(id: Int, title: String, description: String, priority: String, dueDate: String, category: String) {
    findTaskById(id).apply {
        this.title = title
        this.description = description
        this.priority = priority
        this.dueDate = dueDate
        this.category = category
    }
}

fun removeTask(id: Int) {
    taskList.remove(findTaskById(id))
}
