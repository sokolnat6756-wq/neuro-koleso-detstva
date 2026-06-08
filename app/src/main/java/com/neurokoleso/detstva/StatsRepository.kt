package com.neurokoleso.detstva

import android.content.Context

class StatsRepository(context: Context) {

    private val prefs = context.applicationContext
        .getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    var spinCount: Int
        get() = prefs.getInt(KEY_SPIN_COUNT, 0)
        private set(value) = prefs.edit().putInt(KEY_SPIN_COUNT, value).apply()

    var completedTasks: Int
        get() = prefs.getInt(KEY_COMPLETED_TASKS, 0)
        private set(value) = prefs.edit().putInt(KEY_COMPLETED_TASKS, value).apply()

    fun recordSpin(category: TaskCategory) {
        prefs.edit()
            .putInt(KEY_SPIN_COUNT, spinCount + 1)
            .putInt(categoryKey(category), getCategoryCount(category) + 1)
            .commit()
    }

    fun recordTaskCompleted() {
        prefs.edit()
            .putInt(KEY_COMPLETED_TASKS, completedTasks + 1)
            .commit()
    }

    fun getCategoryCount(category: TaskCategory): Int =
        prefs.getInt(categoryKey(category), 0)

    fun getFavoriteCategory(): TaskCategory? {
        return TaskCategory.all
            .maxByOrNull { getCategoryCount(it) }
            ?.takeIf { getCategoryCount(it) > 0 }
    }

    private fun categoryKey(category: TaskCategory): String =
        "category_${category.name}"

    companion object {
        private const val PREFS_NAME = "neuro_wheel_stats"
        private const val KEY_SPIN_COUNT = "spin_count"
        private const val KEY_COMPLETED_TASKS = "completed_tasks"
    }
}
