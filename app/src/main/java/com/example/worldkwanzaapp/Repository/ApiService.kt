package com.example.worldkwanzaapp.Repository

import retrofit2.http.GET

interface ApiService {
    @GET("v6/latest/USD")
    suspend fun getTaxasDeCambio(): Cambio
}