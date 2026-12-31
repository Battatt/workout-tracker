package com.example.workouttracker.domain.validation

import com.example.workouttracker.domain.model.LoadMode
import com.example.workouttracker.domain.model.SetResult
import com.example.workouttracker.domain.model.Side
import com.example.workouttracker.domain.model.TrackingMode

fun TrackingMode.hasValidSides(results: List<SetResult>): Boolean {
    val expectedSides = when (this) {
        TrackingMode.UNILATERAL -> setOf(Side.LEFT, Side.RIGHT)
        TrackingMode.BILATERAL -> setOf(Side.BOTH)
    }
    val resultsSides = results.map { it.side }.toSet()

    return resultsSides == expectedSides && results.size == expectedSides.size
}

fun LoadMode.hasValidLoad(results: List<SetResult>): Boolean {
    return when (this) {
        LoadMode.WEIGHTED -> results.all {
            it.weight != null &&
                    it.weight.isFinite() &&
                    it.weight >= 0
        }

        LoadMode.BODYWEIGHT -> results.all {
            it.weight == null
        }
    }
}

fun List<SetResult>.hasValidRepetitions(): Boolean {
    return all { it.repetitions > 0 }
}