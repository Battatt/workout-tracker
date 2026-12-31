package com.example.workouttracker.domain.usecase.workoutexercise

import com.example.workouttracker.domain.model.LoadMode
import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.transaction.UnitOfWork

class UpdateWorkoutExerciseLoadModeUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(
        workoutExerciseId: Long,
        loadMode: LoadMode
    ): Boolean = unitOfWork.runInTransaction {
        val workoutExercise =
            repository.getWorkoutExerciseById(workoutExerciseId) ?: return@runInTransaction false

        val workout =
            repository.getWorkoutById(workoutExercise.workoutId) ?: return@runInTransaction false

        if (!workout.isActive) return@runInTransaction false

        if (loadMode == workoutExercise.loadMode) return@runInTransaction true

        if (workoutExercise.sets.isNotEmpty()) return@runInTransaction false


        return@runInTransaction repository.updateWorkoutExerciseLoadMode(
            workoutExerciseId,
            loadMode
        )
    }
}