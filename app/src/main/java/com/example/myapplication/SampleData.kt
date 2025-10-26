package com.example.myapplication

fun generateRestaurants(count: Int = 24): List<Restaurant> {
    val cuisines = listOf(
        "Arequipeña", "Peruana", "Chifa", "Marina", "Parrillas",
        "Italiana", "Pizza", "Veggie", "Café & Postres", "Fusión"
    )
    val names = listOf(
        "La Rocoto House", "Sabores del Misti", "Mar & Brasas", "El Chifa Feliz",
        "Trattoria San Lázaro", "Antojitos del Valle", "La Picantería Doña Luz",
        "Pizzería Piedra & Horno", "Verde y Sano", "Café Santa Catalina",
        "AQP Gourmet", "Brasa & Sazón", "Qapac Ñan", "La Casona",
        "La Chomba Moderna", "Sazón Characata", "El Fogón",
        "Ocopa & Más", "El Emolientero", "Punto Fusión",
        "Rústica del Sur", "Costa y Sierra", "Mar Encantado", "Bendita Pasta"
    )

    val result = mutableListOf<Restaurant>()
    for (i in 0 until count) {
        val name = names[i % names.size]
        val cuisine = cuisines[i % cuisines.size]
        val min = 15 + (i % 20)  // solo para variar
        val max = min + 15
        result += Restaurant(
            id = "RES-${(i + 1).toString().padStart(3, '0')}",
            name = name,
            cuisine = cuisine,
            priceRange = "S/ $min - $max"
        )
    }
    return result
}