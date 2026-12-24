package com.example.workouttracker.domain.model

data class Workout(
    val id: Long = UNDEFINED_WORKOUT_ID,
    val name: String? = null,
    val startedAt: Long,
    val completedAt: Long? = null,
    val activeSince: Long? = startedAt,
    val accumulatedDurationMillis: Long = 0,
) {
    val isActive: Boolean
        get() = activeSince != null

    companion object {
        const val UNDEFINED_WORKOUT_ID = 0L
    }
}
