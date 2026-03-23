package com.example.evafinal.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.switchMap
import androidx.lifecycle.viewModelScope
import com.example.evafinal.data.local.VideojuegoDatabase
import com.example.evafinal.data.local.VideojuegoEntity
import com.example.evafinal.data.repository.VideojuegoRepository
import kotlinx.coroutines.launch

/**
 * ViewModel: Actúa como puente entre la Vista (Fragment/Activity) y el Repositorio.
 * Mantiene los datos de la UI durante cambios de configuración (como rotar la pantalla).
 */
class VideojuegoViewModel(application: Application) : AndroidViewModel(application) {

    private val repository: VideojuegoRepository
    
    // LiveData que contiene el texto de búsqueda
    private val query = MutableLiveData("")

    // LiveData que contiene la lista de juegos (filtrada o completa)
    val todosLosVideojuegos: LiveData<List<VideojuegoEntity>>

    init {
        // Inicializa el DAO y el Repositorio al crear el ViewModel
        // IMPORTANTE: Inicializar el repositorio ANTES de cualquier LiveData que lo use
        val dao = VideojuegoDatabase.getDatabase(application).videojuegoDao()
        repository = VideojuegoRepository(dao)

        // Inicializamos el switchMap después de que el repositorio esté listo
        todosLosVideojuegos = query.switchMap { search ->
            if (search.isNullOrEmpty()) {
                repository.todosLosVideojuegos
            } else {
                repository.buscarVideojuegos(search)
            }
        }

        // Inicia la carga de datos desde la API al arrancar
        refrescarDesdeApi()
    }

    /**
     * Actualiza el filtro de búsqueda.
     */
    fun buscar(texto: String) {
        query.value = texto
    }

    /**
     * Llama al repositorio para actualizar la base de datos local con datos nuevos de la API.
     */
    private fun refrescarDesdeApi() {
        viewModelScope.launch {
            repository.refrescarVideojuegos()
        }
    }

    /**
     * Expone una función para obtener el detalle de un juego específico.
     */
    fun obtenerDetalle(id: Int): LiveData<VideojuegoEntity?> {
        return repository.obtenerDetalle(id)
    }
}
