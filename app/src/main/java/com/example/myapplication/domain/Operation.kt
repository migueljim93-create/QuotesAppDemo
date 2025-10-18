package com.example.myapplication.domain

import java.lang.Exception

sealed class Operation<out T> {
    data class Success<out T>(val data: T) : Operation<T>()
    data class Failure(val error: Throwable) : Operation<Nothing>()
    object Loading : Operation<Nothing>()
}