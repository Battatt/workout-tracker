package com.example.workouttracker.domain.usecase.exerciseset

import com.example.workouttracker.domain.model.ExerciseSet
import com.example.workouttracker.domain.model.LoadMode
import com.example.workouttracker.domain.model.SetResult
import com.example.workouttracker.domain.model.Side
import com.example.workouttracker.domain.model.TrackingMode
import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.transaction.UnitOfWork
import com.example.workouttracker.domain.validation.hasValidLoad
import com.example.workouttracker.domain.validation.hasValidRepetitions
import com.example.workouttracker.domain.validation.hasValidSides

class AddExerciseSetUseCase(
    private val repository: WorkoutRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(
        workoutExerciseId: Long,
        results: List<SetResult>
    ): Long? = unitOfWork.runInTransaction {
        val workoutExercise =
            repository.getWorkoutExerciseById(workoutExerciseId) ?: return@runInTransaction null

        val workout =
            repository.getWorkoutById(workoutExercise.workoutId) ?: return@runInTransaction null

        if (!workout.isActive) return@runInTransaction null

        if (!workoutExercise.trackingMode.hasValidSides(results)) return@runInTransaction null

        if (!workoutExercise.loadMode.hasValidLoad(results)) return@runInTransaction null

        if (!results.hasValidRepetitions()) return@runInTransaction null

        val position = (workoutExercise.sets.maxOfOrNull { it.position } ?: -1) + 1

        return@runInTransaction repository.addExerciseSet(
            workoutExerciseId,
            ExerciseSet(
                position = position,
                results = results
            )
        )
    }
}