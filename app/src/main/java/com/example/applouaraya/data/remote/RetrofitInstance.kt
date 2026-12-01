package com.example.applouaraya.data.remote

// Singleton: el cliente Retrofit se crea una sola vez (en el primer uso).
object RetrofitInstance {
    // Debe terminar en "/" y ser https. Reemplazar TU-ID por el de tu proyecto en mockapi.io
    const val BASE_URL = "https://6b050762db01cf463607ed17.mockapi.io/api/v1/"
    val api: ApiService by lazy {
        ApiConfig.crear(BASE_URL).create(ApiService::class.java)
    }
}
