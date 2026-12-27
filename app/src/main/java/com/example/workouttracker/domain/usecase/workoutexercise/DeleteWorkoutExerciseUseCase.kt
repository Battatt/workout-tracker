package com.example.workouttracker.domain.usecase.workoutexercise

import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.transaction.UnitOfWork

class DeleteWorkoutExerciseUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(workoutExerciseId: Long): Boolean = unitOfWork.runInTransaction {
        val workoutExercise =
            repository.getWorkoutExerciseById(workoutExerciseId) ?: return@runInTransaction false
        val workout =
            repository.getWorkoutById(workoutExercise.workoutId) ?: return@runInTransaction false
        if (!workout.isActive) return@runInTransaction false


        return@runInTransaction repository.deleteWorkoutExercise(workoutExerciseId)
    }
}