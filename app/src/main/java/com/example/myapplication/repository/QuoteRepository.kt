package com.example.myapplication.repository

import com.example.myapplication.domain.Operation
import com.example.myapplication.domain.Quote
import com.example.myapplication.network.QuoteService
import java.io.IOException

class QuoteRepository(private val quoteService: QuoteService) {

    suspend fun getQuotes(): Operation<List<Quote>> {
        return try {
            val response = quoteService.getQuotes()
            if (response.isSuccessful) {
                response.body()?.let {
                    Operation.Success(it)
                } ?: Operation.Failure(IOException("Response body is null"))
            } else {
                Operation.Failure(IOException("Error: ${response.code()} ${response.message()}"))
            }
        } catch (e: Exception) {
            Operation.Failure(e)
        }
    }
}