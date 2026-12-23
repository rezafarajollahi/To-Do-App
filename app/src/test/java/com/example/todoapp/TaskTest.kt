package com.example.todoapp

import com.example.todoapp.data.Task
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Test

/**
 * تست سادهٔ واحد برای موجودیت Task.
 */
class TaskTest {

    @Test
    fun task_defaultValues_areCorrect() {
        val task = Task(title = "خرید از سوپرمارکت")

        assertEquals(0L, task.id)
        assertEquals("خرید از سوپرمارکت", task.title)
        assertEquals("", task.description)
        assertFalse(task.isCompleted)
    }

    @Test
    fun task_copy_changesCompletionState() {
        val task = Task(id = 1L, title = "مطالعه", isCompleted = false)
        val toggled = task.copy(isCompleted = !task.isCompleted)

        assertEquals(true, toggled.isCompleted)
        assertEquals(1L, toggled.id)
    }
}
