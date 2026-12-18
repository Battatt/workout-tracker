package com.example.workouttracker.domain.model

data class Workout(
    val id: Long = UNDEFINED_WORKOUT_ID,
    val name: String? = null,
    val date: Long = System.currentTimeMillis(),
    val isActive: Boolean = true,
) {
    companion object {
        const val UNDEFINED_WORKOUT_ID = 0L
    }
}
