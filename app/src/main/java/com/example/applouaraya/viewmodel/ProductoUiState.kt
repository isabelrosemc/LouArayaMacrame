package com.example.applouaraya.viewmodel

import com.example.applouaraya.model.Producto

// Todo lo que el catálogo necesita mostrar: carga, datos o error.
data class ProductoUiState(
    val isLoading: Boolean = false,
    val productos: List<Producto> = emptyList(),
    val errorMessage: String? = null
)
