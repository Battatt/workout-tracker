package com.example.workouttracker.domain.usecase.exerciseset

import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.transaction.UnitOfWork

class DeleteExerciseSetUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(
        exerciseSetId: Long
    ): Boolean = unitOfWork.runInTransaction {
        val workoutExercise =
            repository.getWorkoutExerciseBySetId(exerciseSetId) ?: return@runInTransaction false
        val workout =
            repository.getWorkoutById(workoutExercise.workoutId) ?: return@runInTransaction false

        if (!workout.isActive) return@runInTransaction false

        return@runInTransaction repository.deleteExerciseSet(exerciseSetId)
    }
}