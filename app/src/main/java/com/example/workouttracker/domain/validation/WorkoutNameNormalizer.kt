package com.example.workouttracker.domain.validation

fun String?.normalizeWorkoutName(): String? {
    return this?.trim()?.takeIf { it.isNotEmpty() }
}