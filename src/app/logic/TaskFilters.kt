package app.logic

import app.data.Task
import app.data.taskList
import java.time.LocalDate

fun filterByTitle(tasks: List<Task>, title: String) = tasks.filter { it.title.contains(title, ignoreCase = true) }

fun filterByDescription(tasks: List<Task>, description: String) = tasks.filter { it.description.contains(description, ignoreCase = true) }

fun filterByCategory(tasks: List<Task>, category: String) = tasks.filter { it.category.contains(category, ignoreCase = true) }

fun filterByPriority(tasks: List<Task>, priority: String) = tasks.filter { it.priority.contains(priority, ignoreCase = true) }

fun expiredTasks(tasks: List<Task>) = tasks.filter { LocalDate.parse(it.dueDate) < LocalDate.now() }

fun totalTasks() = taskList.size
fun activeTasks() = taskList.count { !it.isCompleted }
fun completedTasks() = taskList.count { it.isCompleted }
fun completionRate(): Int = if (totalTasks() == 0) 0 else completedTasks() * 100 / totalTasks()

fun priorityStats(): Map<String, Int> = taskList.groupingBy { it.priority }.eachCount()
fun categoryStats(): Map<String, Int> = taskList.groupingBy { it.category }.eachCount()

fun overdueCount(): Int = taskList.count { LocalDate.parse(it.dueDate) < LocalDate.now() && !it.isCompleted }
