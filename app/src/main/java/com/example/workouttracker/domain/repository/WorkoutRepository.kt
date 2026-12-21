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

    suspend fun createWorkoutExercise(workoutExercise: WorkoutExercise): Long

    suspend fun addExerciseSet(
        workoutExerciseId: Long,
        exerciseSet: ExerciseSet
    ): Long

    // Read
    fun observeWorkoutsList(): Flow<List<Workout>>

    fun observeWorkoutById(workoutId: Long): Flow<Workout?>

    fun observeWorkoutExercisesByWorkoutId(workoutId: Long): Flow<List<WorkoutExercise>>

    // Update

    suspend fun updateWorkoutDetails(
        workoutId: Long,
        name: String?,
        date: Long
    )

    suspend fun completeWorkout(workoutId: Long)


    suspend fun updateWorkoutExerciseTrackingMode(
        workoutExerciseId: Long,
        trackingMode: TrackingMode
    )

    suspend fun updateWorkoutExerciseLoadMode(
        workoutExerciseId: Long,
        loadMode: LoadMode
    )

    suspend fun updateExerciseSet(exerciseSet: ExerciseSet)

    // Delete

    suspend fun deleteWorkout(workoutId: Long)

    suspend fun deleteWorkoutExercise(workoutExerciseId: Long)

    suspend fun deleteExerciseSet(exerciseSetId: Long)
}