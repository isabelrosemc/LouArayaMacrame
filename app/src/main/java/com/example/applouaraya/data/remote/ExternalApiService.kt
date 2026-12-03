package com.example.applouaraya.data.remote

import com.example.applouaraya.model.PostExterno
import retrofit2.http.GET

interface ExternalApiService {
    @GET("posts")
    suspend fun getPosts(): List<PostExterno>
}