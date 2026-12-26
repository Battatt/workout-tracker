package com.example.workouttracker.domain.usecase.workout

import com.example.workouttracker.domain.repository.WorkoutRepository

class RenameWorkoutUseCase(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(workoutId: Long, name: String) {
        val normalizedName = name.trim().takeIf { it.isNotEmpty() }
        repository.renameWorkout(workoutId, normalizedName)
    }
}