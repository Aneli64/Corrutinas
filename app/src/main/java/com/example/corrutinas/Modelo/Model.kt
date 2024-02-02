package com.example.corrutinas.Modelo

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext


class VModel() : ViewModel() {
    var isButtonClicked by mutableStateOf(false)
    var llamadasText by mutableStateOf("Llamar API")
    var callCount by mutableStateOf(0)
    var resultState by mutableStateOf("")
    var isLoading by mutableStateOf(false)

    fun cambiaColor() {
        isButtonClicked = !isButtonClicked
    }

    fun bloqueoApp() {
        Thread.sleep(5000)
        callCount++
        llamadasText = "Respuesta de la API ($callCount)"
    }

    /*fun fetchData() {
        callCount = callCount.plus(1)
        //Nos permite crear una corrutina desde un ViewModel
        viewModelScope.launch {
            val result = withContext(Dispatchers.IO) {
                delay(5000)
                "Respuesta de la API ($callCount)"
            }
            resultState = result
        }
    }*/
    
    fun fetchData() {
        //Nos permite crear una corrutina desde un ViewModel
        viewModelScope.launch {
            try {
                isLoading = true
                llamarApi()
            } catch (e: Exception) {
                println("Error ${e.message}")
            } finally {
                isLoading = false
            }
        }
    }

    //Solo funcionan dentro de una corrutina u otra función suspendida
    private suspend fun llamarApi() {
        val result = withContext(Dispatchers.IO) {
            delay(5000)
            "Respuesta de la API"
        }
        resultState = result
    }
}
