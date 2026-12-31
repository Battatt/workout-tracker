package com.example.workouttracker.domain.repository

import com.example.workouttracker.domain.model.ExerciseSet
import com.example.workouttracker.domain.model.LoadMode
import com.example.workouttracker.domain.model.TrackingMode
import com.example.workouttracker.domain.model.Workout
import com.example.workouttracker.domain.model.WorkoutExercise
import kotlinx.coroutines.flow.Flow

interface WorkoutRepository {

    // Create
    suspend fun createWorkout(workout: Workout): Long

    suspend fun addExerciseSet(
        workoutExerciseId: Long,
        exerciseSet: ExerciseSet
    ): Long

    suspend fun addExerciseToWorkout(
        workoutExercise: WorkoutExercise
    ): Long

    // Read
    fun observeWorkoutsList(): Flow<List<Workout>>

    fun observeWorkoutById(workoutId: Long): Flow<Workout?>

    suspend fun getWorkoutById(workoutId: Long): Workout?

    suspend fun getActiveWorkout(): Workout?

    fun observeWorkoutExercisesByWorkoutId(workoutId: Long): Flow<List<WorkoutExercise>>

    suspend fun getWorkoutExercisesByWorkoutId(workoutId: Long): List<WorkoutExercise>

    suspend fun getWorkoutExerciseById(workoutExerciseId: Long): WorkoutExercise?

    fun observeActiveWorkout(): Flow<Workout?>

    suspend fun getWorkoutExerciseBySetId(
        exerciseSetId: Long
    ): WorkoutExercise?

    // Update

    suspend fun renameWorkout(
        workoutId: Long,
        name: String?
    )

    suspend fun completeWorkout(
        workoutId: Long,
        completedAt: Long,
        accumulatedDurationMillis: Long,
    ): Boolean

    suspend fun resumeWorkout(
        workoutId: Long,
        resumedAt: Long,
    ): Boolean


    suspend fun updateWorkoutExerciseTrackingMode(
        workoutExerciseId: Long,
        trackingMode: TrackingMode
    ): Boolean

    suspend fun updateWorkoutExerciseLoadMode(
        workoutExerciseId: Long,
        loadMode: LoadMode
    ): Boolean

    suspend fun updateExerciseSet(exerciseSet: ExerciseSet): Boolean

    // Delete

    suspend fun deleteWorkout(workoutId: Long)

    suspend fun deleteWorkoutExercise(workoutExerciseId: Long): Boolean

    suspend fun deleteExerciseSet(exerciseSetId: Long): Boolean
}