package com.example.myapplication.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myapplication.domain.Operation
import com.example.myapplication.domain.Quote
import com.example.myapplication.domain.usecase.GetQuotesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class QuotesViewModel(private val getQuotesUseCase: GetQuotesUseCase) : ViewModel() {

    private val _operationFlow = MutableStateFlow<Operation<List<Quote>>>(Operation.Loading)
    val operationFlow: StateFlow<Operation<List<Quote>>> = _operationFlow

    fun fetchQuotes() {
        viewModelScope.launch {
            _operationFlow.value = Operation.Loading
            _operationFlow.value = getQuotesUseCase()
        }
    }
}