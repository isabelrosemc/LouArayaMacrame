package com.example.applouaraya.data.remote

import com.example.applouaraya.data.remote.dto.ProductoDto
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

// Endpoints del recurso /productos. Retrofit genera la implementación.
interface ApiService {
    @GET("productos")
    suspend fun getProductos(): List<ProductoDto>

    @GET("productos/{id}")
    suspend fun getProducto(@Path("id") id: Int): ProductoDto

    @POST("productos")
    suspend fun createProducto(@Body producto: ProductoDto): ProductoDto

    @PUT("productos/{id}")
    suspend fun updateProducto(@Path("id") id: Int, @Body producto: ProductoDto): ProductoDto

    @DELETE("productos/{id}")
    suspend fun deleteProducto(@Path("id") id: Int): Response<Unit>
}
