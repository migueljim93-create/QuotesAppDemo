package com.example.myapplication

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.myapplication.domain.Operation
import com.example.myapplication.domain.Quote
import com.example.myapplication.viewModel.QuotesViewModel
import com.example.myapplication.viewModel.QuotesViewModelFactory

class MainActivity : ComponentActivity() {

    private val viewModel: QuotesViewModel by viewModels { QuotesViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MyApp(viewModel)
        }
        viewModel.fetchQuotes()
    }
}

@Composable
fun MyApp(viewModel: QuotesViewModel) {
    val operation by viewModel.operationFlow.collectAsState()

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        when (val op = operation) {
            is Operation.Loading -> CircularProgressIndicator()
            is Operation.Success -> QuoteList(quotes = op.data)
            is Operation.Failure -> Text(text = op.error.message ?: "An unexpected error occurred")
        }
    }
}

@Composable
fun QuoteList(quotes: List<Quote>) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(quotes) { quote ->
            QuoteItem(quote = quote)
        }
    }
}

@Composable
fun QuoteItem(quote: Quote) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(text = "\"${quote.q}\"", style = MaterialTheme.typography.bodyLarge)
        Text(text = "- ${quote.a}", style = MaterialTheme.typography.titleMedium, modifier = Modifier.align(Alignment.End))
    }
}