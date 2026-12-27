package com.example.workouttracker.domain.usecase.workoutexercise

import com.example.workouttracker.domain.model.WorkoutExercise
import com.example.workouttracker.domain.repository.ExerciseRepository
import com.example.workouttracker.domain.repository.WorkoutRepository
import com.example.workouttracker.domain.transaction.UnitOfWork

class AddExerciseToWorkoutUseCase(
    private val workoutRepository: WorkoutRepository,
    private val exerciseRepository: ExerciseRepository,
    private val unitOfWork: UnitOfWork
) {
    suspend operator fun invoke(
        workoutId: Long,
        exerciseId: Long
    ): Long? = unitOfWork.runInTransaction {
        val workout = workoutRepository.getWorkoutById(workoutId)
            ?: return@runInTransaction null
        if (!workout.isActive) return@runInTransaction null
        val exercise = exerciseRepository.getExerciseById(exerciseId)
            ?: return@runInTransaction null

        val workoutExercises =
            workoutRepository.getWorkoutExercisesByWorkoutId(workoutId)
        val position = (workoutExercises.maxOfOrNull { it.position } ?: -1) + 1


        return@runInTransaction workoutRepository.addExerciseToWorkout(
            WorkoutExercise(
                workoutId = workoutId,
                exercise = exercise,
                position = position
            )
        )
    }
}