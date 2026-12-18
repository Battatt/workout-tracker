package com.example.workouttracker.domain.model

data class ExerciseSet(
    val id: Long = UNDEFINED_EXERCISE_SET_ID,
    val position: Int,
    val results: List<SetResult>,
) {
    companion object {
        const val UNDEFINED_EXERCISE_SET_ID = 0L
    }
}
