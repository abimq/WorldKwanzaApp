package com.example.worldkwanzaapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.worldkwanzaapp.Repository.RetrofitClient
import com.example.worldkwanzaapp.uistate.KwanzaUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class KwanzaViewmodel() : ViewModel() {
    private val _uiState = MutableStateFlow(KwanzaUiState())
    val uiState: StateFlow<KwanzaUiState> =
        _uiState.asStateFlow()

//    private val _valorKZ = MutableStateFlow("")
//    val valorKZ = _valorKZ.asStateFlow()

    fun mostrarCambio() {
        viewModelScope.launch {
            val cambioAtual = RetrofitClient.apiService.getTaxasDeCambio()
            _uiState.value = _uiState.value.copy(
                cambio = cambioAtual.rates["USD"] ?: 0.0
            )
        }
    }
}