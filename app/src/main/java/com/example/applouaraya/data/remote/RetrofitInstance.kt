package com.example.applouaraya.data.remote

object RetrofitInstance {
    const val BASE_URL = "http://127.0.0.1:8080/"

    val api: ApiService by lazy {
        ApiConfig.crear(BASE_URL).create(ApiService::class.java)
    }
}