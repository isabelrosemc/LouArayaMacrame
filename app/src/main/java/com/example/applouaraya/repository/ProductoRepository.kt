package com.example.applouaraya.repository

import com.example.applouaraya.data.remote.ApiService
import com.example.applouaraya.data.remote.RetrofitInstance
import com.example.applouaraya.data.remote.dto.toDto
import com.example.applouaraya.data.remote.dto.toModel
import com.example.applouaraya.model.Producto
import retrofit2.HttpException

// Única puerta de acceso a los productos: API REST + catálogo local de respaldo.
class ProductoRepository {
    // get(): si la URL base fuera inválida, el error ocurre dentro del try del ViewModel (no al crearlo)
    private val api: ApiService get() = RetrofitInstance.api

    suspend fun obtenerProductos(): List<Producto> = api.getProductos().map { it.toModel() }

    suspend fun obtenerProducto(id: Int): Producto = api.getProducto(id).toModel()

    suspend fun crearProducto(p: Producto): Producto = api.createProducto(p.toDto()).toModel()

    suspend fun actualizarProducto(p: Producto): Producto = api.updateProducto(p.id, p.toDto()).toModel()

    suspend fun eliminarProducto(id: Int) {
        val respuesta = api.deleteProducto(id)
        if (!respuesta.isSuccessful) throw HttpException(respuesta)
    }

    // Para validar el QR: consulta la API y, si no hay red, el catálogo local
    suspend fun existeProducto(id: Int): Boolean =
        try { obtenerProductos().any { it.id == id } }
        catch (_: Exception) { productosLocales().any { it.id == id } }

    // Respaldo cuando no hay conexión o la API no responde
    fun productosLocales(): List<Producto> = listOf(
        Producto(
            id = 1,
            nombre = "Arco de Macramé",
            categoria = "Matrimonios",
            descripcion = "Arco artesanal para ceremonias.",
            material = "Algodón y madera",
            dimensiones = "200 x 180 cm",
            precio = 120000,
            disponible = true
        ),
        Producto(
            id = 2,
            nombre = "Colgante Festival",
            categoria = "Festivales",
            descripcion = "Decoración artesanal para eventos.",
            material = "Cordón de algodón",
            dimensiones = "80 x 50 cm",
            precio = 45000,
            disponible = true
        ),
        Producto(
            id = 3,
            nombre = "Tapiz Bohemio",
            categoria = "Interiores",
            descripcion = "Tapiz para decoración del hogar.",
            material = "Algodón natural",
            dimensiones = "120 x 80 cm",
            precio = 65000,
            disponible = false
        )
    )
}
