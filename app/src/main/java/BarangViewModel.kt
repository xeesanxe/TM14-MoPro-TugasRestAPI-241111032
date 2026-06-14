package com.example.inventorymobile

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class BarangViewModel : ViewModel() {
    private val _listBarang = MutableLiveData<List<Barang>>()
    val listBarang: LiveData<List<Barang>> = _listBarang

    private val _error = MutableLiveData<String>()
    val error: LiveData<String> = _error

    fun fetchBarang() {
        viewModelScope.launch {
            try {
                val response = ApiConfig.getApiService().getBarang()
                Log.d("BarangViewModel", "Data received: ${response.data.size} items")
                _listBarang.value = response.data
            } catch (e: Exception) {
                Log.e("BarangViewModel", "Error fetching data", e)
                _error.value = e.message
            }
        }
    }
}