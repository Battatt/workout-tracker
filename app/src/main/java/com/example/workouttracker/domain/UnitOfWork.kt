package com.example.workouttracker.domain

interface UnitOfWork {
    suspend fun <T> runInTransaction(block: suspend () -> T): T
}