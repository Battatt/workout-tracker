package com.example.workouttracker.domain.transaction

interface UnitOfWork {
    suspend fun <T> runInTransaction(block: suspend () -> T): T
}