package com.example.evafinal.data.repository

import androidx.lifecycle.LiveData
import com.example.evafinal.data.local.VideojuegoDao
import com.example.evafinal.data.local.VideojuegoEntity
import com.example.evafinal.data.remote.VideojuegoApiService
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class VideojuegoRepository(private val dao: VideojuegoDao) {

    // Configuración de Retrofit
    private val apiService: VideojuegoApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://www.freetogame.com/api/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(VideojuegoApiService::class.java)
    }

    // Se observan los cambios en la base de datos
    val todosLosVideojuegos: LiveData<List<VideojuegoEntity>> = dao.obtenerTodosLosVideojuegos()

    suspend fun refrescarVideojuegos() {
        withContext(Dispatchers.IO) {
            try {
                // Usamos la API (Sin necesidad de API Key, ya que es de free to games)
                val response = apiService.obtenerVideojuegos()
                if (response.isSuccessful) {
                    val dtos = response.body() ?: emptyList()

                    val entidades = dtos.map { dto ->
                        VideojuegoEntity(
                            id = dto.id,
                            nombre = dto.name,
                            imagenUrl = dto.backgroundImage ?: "",
                            fechaLanzamiento = dto.released ?: "",
                            descripcion = dto.shortDescription ?: ""
                        )
                    }
                    // Guardamos los nuevos datos en la base de datos local
                    dao.insertarVideojuegos(entidades)
                }
            } catch (e: Exception) {
            }
        }
    }

    // Usamos una funcioon para buscar por ID
    fun obtenerDetalle(id: Int): LiveData<VideojuegoEntity?> {
        return dao.obtenerVideojuegoPorId(id)
    }

    // Agregamos una funcion para buscar juegos por su respectivo nombre
    fun buscarVideojuegos(query: String): LiveData<List<VideojuegoEntity>> {
        return dao.buscarVideojuegos(query)
    }
}
