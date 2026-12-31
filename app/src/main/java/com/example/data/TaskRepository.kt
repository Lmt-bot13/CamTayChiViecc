package com.example.data

import kotlinx.coroutines.flow.Flow

class TaskRepository(private val taskDao: TaskDao) {
  val allTasks: Flow<List<TaskEntity>> = taskDao.getAllTasks()

  suspend fun addTask(title: String): Long {
    val cleanTitle = title.trim()
    return taskDao.insertTask(
      TaskEntity(title = cleanTitle, isCompleted = false, createdAt = System.currentTimeMillis())
    )
  }

  suspend fun restoreTask(task: TaskEntity) {
    taskDao.insertTask(task)
  }

  suspend fun toggleCompleted(id: Long, isCompleted: Boolean) {
    taskDao.updateCompleted(id = id, isCompleted = isCompleted)
  }

  suspend fun deleteTask(id: Long) {
    taskDao.deleteTaskById(id)
  }
}
