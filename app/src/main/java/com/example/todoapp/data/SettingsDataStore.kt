package com.example.todoapp.data

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// نام فایل DataStore را به‌صورت یک پراپرتی سطح بالای Context تعریف می‌کنیم.
private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "settings")

/**
 * مدیریت ترجیحات کاربر با DataStore (در این پروژه: حالت تاریک/روشن).
 */
class SettingsDataStore(private val context: Context) {

    private val darkThemeKey = booleanPreferencesKey("dark_theme")

    val isDarkTheme: Flow<Boolean> = context.dataStore.data
        .map { preferences -> preferences[darkThemeKey] ?: false }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { preferences -> preferences[darkThemeKey] = enabled }
    }
}
