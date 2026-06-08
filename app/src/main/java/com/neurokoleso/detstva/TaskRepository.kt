package com.neurokoleso.detstva

object TaskRepository {

    private val tasks: List<Task> = TasksData.all

    fun getRandomTask(): Task = tasks.random()

    fun getAllTasks(): List<Task> = tasks

    fun getTasksByCategory(category: TaskCategory): List<Task> =
        tasks.filter { it.category == category }

    fun getCategoryIndex(category: TaskCategory): Int =
        TaskCategory.all.indexOf(category)

    fun getTaskCount(): Int = tasks.size
}
