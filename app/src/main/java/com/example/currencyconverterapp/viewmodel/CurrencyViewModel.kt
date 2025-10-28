package com.example.currencyconverterapp.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.currencyconverterapp.data.repository.CurrencyRepository
import kotlinx.coroutines.launch

class CurrencyViewModel: ViewModel() {
    private val repository = CurrencyRepository()

    private val _result = MutableLiveData<Double>()
    val result : LiveData<Double> = _result


    fun convert(from:String,to: String){
        viewModelScope.launch {
            try {
             _result.value = repository.convert(from,to).result


            }
            catch (e: Exception){
                Log.e("",e.message.toString())
            }
        }
    }
}