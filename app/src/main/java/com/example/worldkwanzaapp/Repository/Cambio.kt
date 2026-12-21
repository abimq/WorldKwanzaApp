package com.example.worldkwanzaapp.Repository

data class Cambio(
    val result: String,
    val base_code: String,
    val rates: Map<String, Double>
)