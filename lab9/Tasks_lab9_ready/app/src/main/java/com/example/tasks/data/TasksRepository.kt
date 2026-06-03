package com.example.tasks.data

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class TasksRepository(
    private val taskDao: TaskDao,
    private val dataStore: DataStore<Preferences>
) {
    private object PreferenceKeys {
        val selectedDate = longPreferencesKey("selected_date")
        val sortMode = stringPreferencesKey("sort_mode")
    }

    val allTasks: Flow<List<TaskEntity>> = taskDao.getAllTasks()

    val userPreferences: Flow<UserPreferences> = dataStore.data
        .catch { exception ->
            if (exception is IOException) {
                emit(androidx.datastore.preferences.core.emptyPreferences())
            } else {
                throw exception
            }
        }
        .map { preferences ->
            val selectedDate = preferences[PreferenceKeys.selectedDate] ?: DateUtils.todayMillis()
            val sortMode = preferences[PreferenceKeys.sortMode]
                ?.let { saved -> SortMode.entries.firstOrNull { it.name == saved } }
                ?: SortMode.DATE_ASC

            UserPreferences(
                selectedDateMillis = DateUtils.normalizeDate(selectedDate),
                sortMode = sortMode
            )
        }

    suspend fun saveSelectedDate(dateMillis: Long) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.selectedDate] = DateUtils.normalizeDate(dateMillis)
        }
    }

    suspend fun saveSortMode(sortMode: SortMode) {
        dataStore.edit { preferences ->
            preferences[PreferenceKeys.sortMode] = sortMode.name
        }
    }

    suspend fun insertTask(task: TaskEntity) = taskDao.insert(task)

    suspend fun updateTask(task: TaskEntity) = taskDao.update(task)

    suspend fun deleteTask(task: TaskEntity) = taskDao.delete(task)
}
