package com.example.todoapp

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.todoapp.data.SettingsDataStore
import com.example.todoapp.data.Task
import com.example.todoapp.data.TaskRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel برای صفحهٔ کارها؛ وضعیت UI را در StateFlow نگه می‌دارد.
 */
class TodoViewModel(
    private val repository: TaskRepository,
    private val settingsDataStore: SettingsDataStore
) : ViewModel() {

    // لیست کارها: با تغییر دیتابیس به‌صورت خودکار به‌روز می‌شود.
    val tasks: StateFlow<List<Task>> = repository.tasks.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = emptyList()
    )

    // ترجیح حالت تاریک از DataStore
    val isDarkTheme: StateFlow<Boolean> = settingsDataStore.isDarkTheme.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = false
    )

    fun addTask(title: String, description: String) {
        viewModelScope.launch { repository.addTask(title, description) }
    }

    fun updateTask(task: Task) {
        viewModelScope.launch { repository.updateTask(task) }
    }

    fun toggleTask(task: Task) {
        viewModelScope.launch { repository.toggleTask(task) }
    }

    fun deleteTask(task: Task) {
        viewModelScope.launch { repository.deleteTask(task) }
    }

    fun clearCompleted() {
        viewModelScope.launch { repository.clearCompleted() }
    }

    fun setDarkTheme(enabled: Boolean) {
        viewModelScope.launch { settingsDataStore.setDarkTheme(enabled) }
    }

    companion object {
        /**
         * فکتوری برای ساخت ViewModel به‌همراه وابستگی‌های موردنیاز.
         */
        fun factory(repository: TaskRepository, settingsDataStore: SettingsDataStore) =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(TodoViewModel::class.java)) {
                        return TodoViewModel(repository, settingsDataStore) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
                }
            }
    }
}
