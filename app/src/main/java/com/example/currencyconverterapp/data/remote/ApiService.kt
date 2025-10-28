package com.example.currencyconverterapp.data.remote

import com.example.currencyconverterapp.data.model.ConversionResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("convert")
    suspend fun convertCurrency(
        @Query("from") from : String,
       @Query("to") to: String
    ): ConversionResponse
}