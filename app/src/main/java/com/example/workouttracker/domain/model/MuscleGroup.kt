package com.example.workouttracker.domain.model

data class MuscleGroup(
    val id: Long = UNDEFINED_MUSCLE_GROUP_ID,
    val name: String,
) {
    companion object {
        const val UNDEFINED_MUSCLE_GROUP_ID = 0L
    }
}
