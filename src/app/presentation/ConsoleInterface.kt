package app.presentation

import app.data.*
import app.logic.*
import java.time.LocalDate

fun startMenu() {
    println("📋 Task Management System")
    while (true) {
        println("1. Просмотр задач")
        println("2. Добавить задачу")
        println("3. Выполнить задачу")
        println("4. Изменить задачу")
        println("5. Удалить задачу")
        println("6. Поиск и фильтр")
        println("7. Статистика")
        println("8. Выход")
        print(": ")

        when (readln()) {
            "1" -> showTasks()
            "2" -> addTaskPrompt()
            "3" -> completeTaskPrompt()
            "4" -> editTaskPrompt()
            "5" -> deleteTaskPrompt()
            "6" -> searchAndFilterPrompt()
            "7" -> showStats()
            "8" -> return println("Завершение работы.")
            else -> println("Ошибка: неверный ввод!")
        }
    }
}

fun showTasks() {
    println("1. Все  2. Активные  3. Завершенные")
    val option = readln()
    val list = when (option) {
        "1" -> fetchTasks("Все")
        "2" -> fetchTasks("Активные")
        "3" -> fetchTasks("Завершенные")
        else -> return println("Ошибка: неверный выбор!")
    }

    if (list.isEmpty()) println("Нет задач.") else list.forEach { displayTask(it) }
}

fun displayTask(t: Task) {
    println("ID=${t.id} | ${t.title} | Приоритет=${t.priority} | Выполнена=${t.isCompleted}")
    println("Описание: ${t.description}")
    println("Категория: ${t.category} | Дата: ${t.dueDate} | Создана: ${t.createdAt}")
    println("----------")
}

fun addTaskPrompt() {
    print("Название: ")
    val title = readln().ifBlank { return println("Название не может быть пустым!") }
    print("Описание: ")
    val description = readln()
    print("Приоритет (Низкий / Средний / Высокий / Срочный): ")
    val priority = readln()
    print("Дата (ГГГГ-ММ-ДД, пусто — сегодня): ")
    val date = readln().ifBlank { LocalDate.now().toString() }
    if (!isValidDate(date)) return println("Ошибка: неверная дата!")
    print("Категория: ")
    val category = readln()

    createTask(title, description, priority, date, category)
    println("Задача добавлена! ID=${taskIdCounter - 1}")
}

fun completeTaskPrompt() {
    print("Введите ID задачи: ")
    val id = readln()
    if (!isValidId(id)) return println("Ошибка: задача не найдена!")
    completeTask(id.toInt())
    println("Задача отмечена завершённой.")
}

fun editTaskPrompt() {
    print("Введите ID задачи: ")
    val id = readln()
    if (!isValidId(id)) return println("Ошибка: нет задачи с таким ID.")
    val t = findTaskById(id.toInt())
    if (t.isCompleted) return println("Нельзя редактировать завершённые задачи.")

    print("Новое название (было ${t.title}): ")
    val title = readln().ifBlank { t.title }
    print("Новое описание: ")
    val desc = readln().ifBlank { t.description }
    print("Приоритет: ")
    val pr = readln().ifBlank { t.priority }
    print("Дата: ")
    val date = readln().ifBlank { t.dueDate }
    if (!isValidDate(date)) return println("Ошибка: неверный формат даты.")
    print("Категория: ")
    val cat = readln().ifBlank { t.category }

    modifyTask(t.id, title, desc, pr, date, cat)
    println("Задача успешно изменена.")
}

fun deleteTaskPrompt() {
    print("Введите ID: ")
    val id = readln()
    if (!isValidId(id)) return println("Ошибка: задача не найдена.")
    print("Удалить задачу? (Да/Нет): ")
    if (readln().equals("Да", true)) {
        removeTask(id.toInt())
        println("Задача удалена.")
    }
}

fun searchAndFilterPrompt() {
    var list = fetchTasks("Все")
    print("Поиск по названию: ")
    readln().takeIf { it.isNotBlank() }?.let { list = filterByTitle(list, it) }
    print("Поиск по описанию: ")
    readln().takeIf { it.isNotBlank() }?.let { list = filterByDescription(list, it) }
    print("Категория: ")
    readln().takeIf { it.isNotBlank() }?.let { list = filterByCategory(list, it) }
    print("Приоритет: ")
    readln().takeIf { it.isNotBlank() }?.let { list = filterByPriority(list, it) }

    print("Показать только просроченные? (Да/Нет): ")
    if (readln().equals("Да", true)) list = expiredTasks(list)

    if (list.isEmpty()) println("Совпадений не найдено.") else list.forEach { displayTask(it) }
}

fun showStats() {
    println("Всего: ${totalTasks()}")
    println("Выполнено: ${completedTasks()}")
    println("Активные: ${activeTasks()}")
    println("Процент выполнения: ${completionRate()}%")
    println("По приоритетам: ${priorityStats()}")
    println("По категориям: ${categoryStats()}")
    println("Просроченные: ${overdueCount()}")
}
