package com.example.workouttracker.domain.usecase.workout

import com.example.workouttracker.domain.repository.WorkoutRepository

class DeleteWorkoutUseCase(
    private val repository: WorkoutRepository
) {
    suspend operator fun invoke(workoutId: Long) {
        repository.deleteWorkout(workoutId)
    }
}