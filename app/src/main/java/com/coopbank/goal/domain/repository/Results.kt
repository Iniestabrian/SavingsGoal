package com.coopbank.goal.domain.repository

// domain/util/Result.kt
sealed class Results<out T> {
    object Loading : Results<Nothing>()
    data class Success<T>(val data: T) : Results<T>()
    data class Error(val message: String, val throwable: Throwable? = null) : Results<Nothing>()
}