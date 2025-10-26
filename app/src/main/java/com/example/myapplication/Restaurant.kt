package com.example.myapplication

data class Restaurant(
    val id: String,            // ID interno (p.ej., "RES-001")
    val name: String,          // Nombre del restaurante
    val cuisine: String,       // Tipo de cocina (Peruana, Arequipeña, Chifa, etc.)
    val priceRange: String     // Rango de precios (e.g., "S/ 20 - 35")
)