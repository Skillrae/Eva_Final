package com.example.evafinal

import com.example.evafinal.data.local.VideojuegoEntity
import org.junit.Assert.assertEquals
import org.junit.Test

class VideojuegoRepositoryTest {

    @Test
    fun `mapeo de datos simple`() {
        val videojuego = VideojuegoEntity(
            id = 1,
            nombre = "Zelda",
            imagenUrl = "url",
            fechaLanzamiento = "2023-05-12"
        )
        
        assertEquals("Zelda", videojuego.nombre)
    }
}