package com.example.workouttracker.domain.usecase.workout

import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.validation.normalizeWorkoutName

class RenameWorkoutUseCase(
    private val repository: WorkoutRepository,
) {
    suspend operator fun invoke(workoutId: Long, name: String) {
        repository.renameWorkout(workoutId, name.normalizeWorkoutName())
    }
}