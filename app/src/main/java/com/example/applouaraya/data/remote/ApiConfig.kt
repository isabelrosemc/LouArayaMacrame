package com.example.applouaraya.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

// Construye el cliente Retrofit (http o https + URL base terminada en "/"). Lo usa RetrofitInstance.
object ApiConfig {
    fun crear(baseUrl: String): Retrofit {
        require(
            (baseUrl.startsWith("http://") || baseUrl.startsWith("https://")) &&
                    baseUrl.endsWith("/")
        ) {
            "La BASE_URL debe iniciar con http:// o https:// y terminar con '/'"
        }
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}