package com.example.workouttracker.domain.model

data class WorkoutExercise(
    val id: Long = UNDEFINED_WORKOUT_EXERCISE_ID,
    val workoutId: Long,
    val exercise: Exercise,
    val position: Int,
    val trackingMode: TrackingMode = exercise.defaultTrackingMode,
    val loadMode: LoadMode = exercise.defaultLoadMode,
    val sets: List<ExerciseSet> = emptyList(),
) {
    companion object {
        const val UNDEFINED_WORKOUT_EXERCISE_ID = 0L
    }
}