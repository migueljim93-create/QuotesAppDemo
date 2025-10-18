package com.example.myapplication.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.myapplication.domain.usecase.GetQuotesUseCase
import com.example.myapplication.network.RetrofitProvider
import com.example.myapplication.repository.QuoteRepository

class QuotesViewModelFactory : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuotesViewModel::class.java)) {
            val quoteService = RetrofitProvider.service
            val quoteRepository = QuoteRepository(quoteService)
            val getQuotesUseCase = GetQuotesUseCase(quoteRepository)
            @Suppress("UNCHECKED_CAST")
            return QuotesViewModel(getQuotesUseCase) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}