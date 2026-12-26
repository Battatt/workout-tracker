package com.example.workouttracker.domain.usecase.workout

import com.example.workouttracker.domain.transaction.UnitOfWork
import com.example.workouttracker.domain.repository.WorkoutRepository

class ResumeWorkoutUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork,
) {
    suspend operator fun invoke(workoutId: Long): Boolean = unitOfWork.runInTransaction {
        val workout = repository.getWorkoutById(workoutId) ?: return@runInTransaction false
        if (workout.isActive) return@runInTransaction false

        val activeWorkout = repository.getActiveWorkout()
        if (activeWorkout != null) return@runInTransaction false

        return@runInTransaction repository.resumeWorkout(
            workoutId,
            System.currentTimeMillis()
        )
    }
}