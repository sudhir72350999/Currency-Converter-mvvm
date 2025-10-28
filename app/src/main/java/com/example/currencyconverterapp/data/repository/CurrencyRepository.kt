package com.example.currencyconverterapp.data.repository

import com.example.currencyconverterapp.data.remote.RetrofitInstance

class CurrencyRepository {
    suspend fun convert(from: String, to: String) = RetrofitInstance.api.convertCurrency(from,to)
}