package com.example.workouttracker.domain.usecase.workout

import com.example.workouttracker.domain.transaction.UnitOfWork
import com.example.workouttracker.domain.model.Side
import com.example.workouttracker.domain.model.TrackingMode
import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.validation.hasValidLoad
import com.example.workouttracker.domain.validation.hasValidRepetitions
import com.example.workouttracker.domain.validation.hasValidSides

class CompleteWorkoutUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(workoutId: Long): Boolean = unitOfWork.runInTransaction {
        val workout = repository.getWorkoutById(workoutId) ?: return@runInTransaction false

        val activeSince = workout.activeSince ?: return@runInTransaction false

        val exercises = repository.getWorkoutExercisesByWorkoutId(workoutId)
        if (exercises.isEmpty()) {
            return@runInTransaction false
        }

        for (exercise in exercises) {
            if (exercise.sets.isEmpty()) return@runInTransaction false

            for (set in exercise.sets) {
                if (!exercise.trackingMode.hasValidSides(set.results))
                    return@runInTransaction false

                if (!exercise.loadMode.hasValidLoad(set.results))
                    return@runInTransaction false

                if (!set.results.hasValidRepetitions())
                    return@runInTransaction false
            }
        }

        val completedAt = System.currentTimeMillis()
        val accumulatedDurationMillis =
            workout.accumulatedDurationMillis + (completedAt - activeSince)

        repository.completeWorkout(
            workoutId = workoutId,
            completedAt = completedAt,
            accumulatedDurationMillis = accumulatedDurationMillis
        )
    }
}