package com.example.workouttracker.domain.usecase.workout

import com.example.workouttracker.domain.transaction.UnitOfWork
import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.domain.repository.WorkoutRepository

class CreateWorkoutUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(
        name: String? = null,
    ): Long? = unitOfWork.runInTransaction {
        val activeWorkout = repository.getActiveWorkout()
        if (activeWorkout != null) return@runInTransaction null


        return@runInTransaction repository.createWorkout(
            Workout(
                name = name,
                startedAt = System.currentTimeMillis(),
            )
        )

    }
}