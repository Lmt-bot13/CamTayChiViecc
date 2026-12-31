package com.example.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.data.TaskEntity
import com.example.data.TaskRepository
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

enum class TaskFilter {
  ALL,
  ACTIVE,
  COMPLETED,
}

data class TaskUiState(
  val tasks: List<TaskEntity> = emptyList(),
  val filteredTasks: List<TaskEntity> = emptyList(),
  val filter: TaskFilter = TaskFilter.ALL,
  val inputText: String = "",
  val showEmptyInputError: Boolean = false,
  val totalCount: Int = 0,
  val activeCount: Int = 0,
  val completedCount: Int = 0,
  val isLoading: Boolean = true,
)

sealed interface TaskEvent {
  data object TaskAdded : TaskEvent

  data class TaskDeleted(val task: TaskEntity) : TaskEvent
}

class TaskViewModel(private val repository: TaskRepository) : ViewModel() {

  private val filterState = MutableStateFlow(TaskFilter.ALL)
  private val inputTextState = MutableStateFlow("")
  private val showEmptyErrorState = MutableStateFlow(false)

  private val _events = MutableSharedFlow<TaskEvent>()
  val events: SharedFlow<TaskEvent> = _events.asSharedFlow()

  private var lastDeletedTask: TaskEntity? = null

  val uiState: StateFlow<TaskUiState> =
    combine(repository.allTasks, filterState, inputTextState, showEmptyErrorState) {
        tasks,
        filter,
        input,
        showError ->
        val filtered =
          when (filter) {
            TaskFilter.ALL -> tasks
            TaskFilter.ACTIVE -> tasks.filter { !it.isCompleted }
            TaskFilter.COMPLETED -> tasks.filter { it.isCompleted }
          }
        val activeCount = tasks.count { !it.isCompleted }
        val completedCount = tasks.size - activeCount
        TaskUiState(
          tasks = tasks,
          filteredTasks = filtered,
          filter = filter,
          inputText = input,
          showEmptyInputError = showError,
          totalCount = tasks.size,
          activeCount = activeCount,
          completedCount = completedCount,
          isLoading = false,
        )
      }
      .stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = TaskUiState(),
      )

  fun onInputChanged(value: String) {
    inputTextState.value = value
    if (showEmptyErrorState.value && value.isNotBlank()) {
      showEmptyErrorState.value = false
    }
  }

  fun onClearInput() {
    inputTextState.value = ""
    showEmptyErrorState.value = false
  }

  fun onFilterSelected(filter: TaskFilter) {
    filterState.value = filter
  }

  fun onAddTask() {
    val trimmed = inputTextState.value.trim()
    if (trimmed.isEmpty()) {
      showEmptyErrorState.value = true
      return
    }
    showEmptyErrorState.value = false
    inputTextState.value = ""
    viewModelScope.launch {
      repository.addTask(trimmed)
      _events.emit(TaskEvent.TaskAdded)
    }
  }

  fun onToggleTask(task: TaskEntity) {
    viewModelScope.launch { repository.toggleCompleted(id = task.id, isCompleted = !task.isCompleted) }
  }

  fun onDeleteTask(task: TaskEntity) {
    lastDeletedTask = task
    viewModelScope.launch {
      repository.deleteTask(task.id)
      _events.emit(TaskEvent.TaskDeleted(task))
    }
  }

  fun onUndoDelete(task: TaskEntity? = lastDeletedTask) {
    val target = task ?: return
    lastDeletedTask = null
    viewModelScope.launch { repository.restoreTask(target) }
  }

  class Factory(private val repository: TaskRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
      if (modelClass.isAssignableFrom(TaskViewModel::class.java)) {
        return TaskViewModel(repository) as T
      }
      throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
    }
  }
}
