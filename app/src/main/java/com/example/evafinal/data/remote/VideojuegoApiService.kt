package com.example.evafinal.data.remote

import retrofit2.Response
import retrofit2.http.GET

//Aplicaremos la interfaz para obtener la lista de juegos gratuitos.

interface VideojuegoApiService {
    @GET("games")
    suspend fun obtenerVideojuegos(): Response<List<VideojuegoDto>>
}
