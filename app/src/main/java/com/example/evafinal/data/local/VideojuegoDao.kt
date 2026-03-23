package com.example.evafinal.data.local

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface VideojuegoDao {

    // Solicitaremos los juegos por nombre
    @Query("SELECT * FROM videojuegos ORDER BY nombre ASC")
    fun obtenerTodosLosVideojuegos(): LiveData<List<VideojuegoEntity>>

    // Insertamos una lista de juegos
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertarVideojuegos(videojuegos: List<VideojuegoEntity>)

    // Buscamos un juego por su ID
    @Query("SELECT * FROM videojuegos WHERE id = :id")
    fun obtenerVideojuegoPorId(id: Int): LiveData<VideojuegoEntity?>

    // Agregamos la funcion para buscar por nombre
    @Query("SELECT * FROM videojuegos WHERE nombre LIKE '%' || :query || '%' ORDER BY nombre ASC")
    fun buscarVideojuegos(query: String): LiveData<List<VideojuegoEntity>>

    // Con esto limpiamos la base de datos local
    @Query("DELETE FROM videojuegos")
    suspend fun borrarTodos()
}