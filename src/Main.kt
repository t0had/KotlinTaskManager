import app.presentation.startMenu

fun main() {
    try {
        startMenu()
    } catch (ex: Exception) {
        println("Ошибка: ${ex.message}")
    }
}
