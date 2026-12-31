package com.example.workouttracker.domain.usecase.exerciseset

import com.example.workouttracker.domain.model.SetResult
import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.transaction.UnitOfWork
import com.example.workouttracker.domain.validation.hasValidLoad
import com.example.workouttracker.domain.validation.hasValidRepetitions
import com.example.workouttracker.domain.validation.hasValidSides

class UpdateExerciseSetUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(
        exerciseSetId: Long,
        results: List<SetResult>
    ): Boolean = unitOfWork.runInTransaction {
        val workoutExercise =
            repository.getWorkoutExerciseBySetId(exerciseSetId)
                ?: return@runInTransaction false

        val exerciseSet =
            workoutExercise.sets.find { it.id == exerciseSetId }
                ?: return@runInTransaction false

        if (!workoutExercise.trackingMode.hasValidSides(results)) return@runInTransaction false

        if (!workoutExercise.loadMode.hasValidLoad(results)) return@runInTransaction false

        if (!results.hasValidRepetitions()) return@runInTransaction false

        return@runInTransaction repository.updateExerciseSet(exerciseSet.copy(
            results = results
        ))
    }
}