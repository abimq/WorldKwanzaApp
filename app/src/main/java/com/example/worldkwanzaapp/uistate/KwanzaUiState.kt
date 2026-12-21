package com.example.worldkwanzaapp.uistate


data class KwanzaUiState(
    val cambio: Double = 0.0,
    val isLoading: Boolean = false,
    val error: String? = null,
)
