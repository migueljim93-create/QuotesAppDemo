package com.example.myapplication.domain.usecase

import com.example.myapplication.domain.Operation
import com.example.myapplication.domain.Quote
import com.example.myapplication.repository.QuoteRepository

class GetQuotesUseCase(private val quoteRepository: QuoteRepository) {
    suspend operator fun invoke(): Operation<List<Quote>> = quoteRepository.getQuotes()
}