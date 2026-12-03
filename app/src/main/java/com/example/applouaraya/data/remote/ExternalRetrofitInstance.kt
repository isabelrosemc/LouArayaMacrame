package com.example.applouaraya.data.remote

object ExternalRetrofitInstance {
    const val BASE_URL = "https://jsonplaceholder.typicode.com/"

    val api: ExternalApiService by lazy {
        ApiConfig.crear(BASE_URL).create(ExternalApiService::class.java)
    }
}