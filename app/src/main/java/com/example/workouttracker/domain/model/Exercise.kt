package com.example.workouttracker.domain.model

data class Exercise(
    val id: Long = UNDEFINED_EXERCISE_ID,
    val name: String,
    val primaryMuscleGroup: MuscleGroup,
    val secondaryMuscleGroups: List<MuscleGroup> = emptyList(),
    val defaultTrackingMode: TrackingMode,
    val defaultLoadMode: LoadMode,
) {
    companion object {
        const val UNDEFINED_EXERCISE_ID = 0L
    }
}
