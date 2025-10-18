package com.example.myapplication.network

import com.example.myapplication.domain.Quote
import retrofit2.Response
import retrofit2.http.GET



interface QuoteService {

    @GET("/api/quotes")
    suspend fun getQuotes(): Response<List<Quote>>

}