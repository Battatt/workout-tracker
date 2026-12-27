package com.example.workouttracker.domain.repository

import com.example.workouttracker.domain.model.Exercise
import com.example.workouttracker.domain.model.MuscleGroup
import kotlinx.coroutines.flow.Flow

interface ExerciseRepository {

    // Create
    suspend fun createExercise(exercise: Exercise): Long


    // Read
    fun observeExercises(): Flow<List<Exercise>>

    fun observeMuscleGroups(): Flow<List<MuscleGroup>>

    fun observeExerciseById(exerciseId: Long): Flow<Exercise?>

    suspend fun getExerciseById(exerciseId: Long): Exercise?

    // Update
    suspend fun updateExercise(exercise: Exercise)

    // Delete
    suspend fun deleteExercise(exerciseId: Long): Boolean
}