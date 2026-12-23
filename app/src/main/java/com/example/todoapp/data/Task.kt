package com.example.todoapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * موجودیت (Entity) یک کار روزانه.
 * با استفاده از Room روی جدولی به نام "tasks" ذخیره می‌شود.
 */
@Entity(tableName = "tasks")
data class Task(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val title: String,
    val description: String = "",
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
