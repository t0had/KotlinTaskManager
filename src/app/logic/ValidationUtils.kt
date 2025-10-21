package app.logic

import app.data.taskList
import java.time.LocalDate

fun isValidId(id: String): Boolean {
    val numericId = id.toIntOrNull() ?: return false
    return taskList.any { it.id == numericId }
}

fun isValidDate(date: String): Boolean = try {
    LocalDate.parse(date)
    true
} catch (_: Exception) {
    false
}
