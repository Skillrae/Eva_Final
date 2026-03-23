package com.example.evafinal.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

// Definimos la estructura de la tabla
@Entity(tableName = "videojuegos")
data class VideojuegoEntity(
    // Identificador único para cada videojuego, clave primaria
    @PrimaryKey val id: Int,
    // Nombre del videojuego (ej: "Zelda")
    val nombre: String,
    val imagenUrl: String,
    val fechaLanzamiento: String,
    // Descripción del videojuego
    val descripcion: String = "",
    val esFavorito: Boolean = false
)