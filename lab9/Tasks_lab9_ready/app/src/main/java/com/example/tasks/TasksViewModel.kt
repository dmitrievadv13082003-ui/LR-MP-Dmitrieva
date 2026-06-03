package com.example.tasks

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.tasks.data.DateUtils
import com.example.tasks.data.SortMode
import com.example.tasks.data.TaskEntity
import com.example.tasks.data.TasksDatabase
import com.example.tasks.data.TasksRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private data class LocalScreenState(
    val showEditor: Boolean = false,
    val editorTask: TaskEntity? = null,
    val detailsTask: TaskEntity? = null,
    val showDatePicker: Boolean = false
)

data class TasksUiState(
    val selectedDateMillis: Long = DateUtils.todayMillis(),
    val sortMode: SortMode = SortMode.DATE_ASC,
    val tasks: List<TaskEntity> = emptyList(),
    val showEditor: Boolean = false,
    val editorTask: TaskEntity? = null,
    val detailsTask: TaskEntity? = null,
    val showDatePicker: Boolean = false
)

class TasksViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = TasksRepository(
        taskDao = TasksDatabase.getDatabase(application).taskDao(),
        dataStore = application.dataStore
    )

    private val localState = MutableStateFlow(LocalScreenState())

    val uiState = combine(
        repository.allTasks,
        repository.userPreferences,
        localState
    ) { tasks, preferences, screen ->
        val selectedDate = preferences.selectedDateMillis
        val selectedDayTasks = tasks
            .filter { it.dateMillis == selectedDate }
            .sortedWith(preferences.sortMode.comparator())

        TasksUiState(
            selectedDateMillis = selectedDate,
            sortMode = preferences.sortMode,
            tasks = selectedDayTasks,
            showEditor = screen.showEditor,
            editorTask = screen.editorTask,
            detailsTask = screen.detailsTask,
            showDatePicker = screen.showDatePicker
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = TasksUiState()
    )

    fun selectDate(dateMillis: Long) {
        val normalized = DateUtils.normalizeDate(dateMillis)
        if (normalized < DateUtils.todayMillis()) return
        viewModelScope.launch { repository.saveSelectedDate(normalized) }
    }

    fun selectNextDate() {
        selectDate(DateUtils.addDays(uiState.value.selectedDateMillis, 1))
    }

    fun selectPreviousDate() {
        val previousDate = DateUtils.addDays(uiState.value.selectedDateMillis, -1)
        selectDate(previousDate)
    }

    fun changeSort(sortMode: SortMode) {
        viewModelScope.launch { repository.saveSortMode(sortMode) }
    }

    fun openCreateTask() {
        localState.value = localState.value.copy(showEditor = true, editorTask = null, detailsTask = null)
    }

    fun openEditTask(task: TaskEntity) {
        localState.value = localState.value.copy(showEditor = true, editorTask = task, detailsTask = null)
    }

    fun closeEditor() {
        localState.value = localState.value.copy(showEditor = false, editorTask = null)
    }

    fun openDetails(task: TaskEntity) {
        localState.value = localState.value.copy(detailsTask = task, showEditor = false, editorTask = null)
    }

    fun closeDetails() {
        localState.value = localState.value.copy(detailsTask = null)
    }

    fun openDatePicker() {
        localState.value = localState.value.copy(showDatePicker = true)
    }

    fun closeDatePicker() {
        localState.value = localState.value.copy(showDatePicker = false)
    }

    fun saveTask(
        id: Int?,
        title: String,
        description: String,
        dateMillis: Long,
        hour: Int,
        minute: Int
    ) {
        val cleanTitle = title.trim().ifEmpty { "Без названия" }
        val task = TaskEntity(
            id = id ?: 0,
            title = cleanTitle,
            description = description.trim(),
            dateMillis = DateUtils.normalizeDate(dateMillis),
            hour = hour.coerceIn(0, 23),
            minute = minute.coerceIn(0, 59),
            createdAt = localState.value.editorTask?.createdAt ?: System.currentTimeMillis()
        )

        viewModelScope.launch {
            if (id == null) {
                repository.insertTask(task)
            } else {
                repository.updateTask(task)
            }
            repository.saveSelectedDate(task.dateMillis)
            closeEditor()
        }
    }

    fun deleteTask(task: TaskEntity) {
        viewModelScope.launch {
            repository.deleteTask(task)
            closeDetails()
        }
    }

    private fun SortMode.comparator(): Comparator<TaskEntity> {
        return when (this) {
            SortMode.DATE_ASC -> compareBy<TaskEntity> { it.dateMillis }
                .thenBy { it.hour }
                .thenBy { it.minute }
                .thenBy { it.title.lowercase() }

            SortMode.DATE_DESC -> compareByDescending<TaskEntity> { it.dateMillis }
                .thenByDescending { it.hour }
                .thenByDescending { it.minute }
                .thenBy { it.title.lowercase() }

            SortMode.TITLE_ASC -> compareBy<TaskEntity> { it.title.lowercase() }
                .thenBy { it.dateMillis }
                .thenBy { it.hour }
                .thenBy { it.minute }
        }
    }
}
