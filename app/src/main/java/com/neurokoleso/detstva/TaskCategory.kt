package com.neurokoleso.detstva

enum class TaskCategory(
    val emoji: String,
    val displayName: String,
    val colorResId: Int
) {
    CREATIVITY("🎨", "Творчество", R.color.category_creativity),
    MOVEMENT("🤸", "Движение", R.color.category_movement),
    RIDDLES("🧠", "Загадки", R.color.category_riddles),
    FUN("😂", "Веселье", R.color.category_fun),
    KINDNESS("❤️", "Добрые дела", R.color.category_kindness),
    LEARNING("📚", "Развитие", R.color.category_learning),
    ROBOT("🤖", "Робот-миссии", R.color.category_robot),
    SURPRISE("🌈", "Сюрпризы", R.color.category_surprise);

    companion object {
        val all = entries.toList()
    }
}

data class Task(
    val title: String,
    val description: String,
    val category: TaskCategory
)
