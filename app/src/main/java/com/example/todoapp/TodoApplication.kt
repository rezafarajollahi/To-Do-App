package com.example.todoapp

import android.app.Application
import com.example.todoapp.data.AppDatabase
import com.example.todoapp.data.SettingsDataStore
import com.example.todoapp.data.TaskRepository

/**
 * کلاس Application برای ساخت وابستگی‌ها به‌صورت یک‌بار (Manual Dependency Injection).
 */
class TodoApplication : Application() {

    val database: AppDatabase by lazy { AppDatabase.getInstance(this) }
    val repository: TaskRepository by lazy { TaskRepository(database.taskDao()) }
    val settingsDataStore: SettingsDataStore by lazy { SettingsDataStore(this) }
}
