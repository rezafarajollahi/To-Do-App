package com.example.todoapp.data

import kotlinx.coroutines.flow.Flow

/**
 * لایه‌ی Repository: منبع واحد داده برای ViewModel.
 * در پروژه‌های بزرگ‌تر می‌توان چند DataSource را اینجا ترکیب کرد.
 */
class TaskRepository(private val taskDao: TaskDao) {

    val tasks: Flow<List<Task>> = taskDao.getAllTasks()

    suspend fun addTask(title: String, description: String) {
        if (title.isBlank()) return
        taskDao.insert(
            Task(
                title = title.trim(),
                description = description.trim()
            )
        )
    }

    suspend fun updateTask(task: Task) {
        if (task.title.isBlank()) return
        taskDao.update(task.copy(title = task.title.trim(), description = task.description.trim()))
    }

    suspend fun toggleTask(task: Task) {
        taskDao.update(task.copy(isCompleted = !task.isCompleted))
    }

    suspend fun deleteTask(task: Task) {
        taskDao.delete(task)
    }

    suspend fun clearCompleted() {
        taskDao.deleteCompleted()
    }
}
