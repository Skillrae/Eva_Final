package com.example.evafinal.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase


@Database(entities = [VideojuegoEntity::class], version = 3, exportSchema = false)
// Definimos una claese abstracta que sirve como punto de partida para la base de datos
abstract class VideojuegoDatabase : RoomDatabase() {
    abstract fun videojuegoDao(): VideojuegoDao
    companion object {
        // Utilizamos instance y hacemos que los cambios sean visibles
        @Volatile
        private var INSTANCE: VideojuegoDatabase? = null

        fun getDatabase(context: Context): VideojuegoDatabase {
            return INSTANCE ?: synchronized(this) {
                // Se crea la base de datos utilizando Room.databaseBuilder
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    VideojuegoDatabase::class.java,
                    "videojuego_database"
                )
                    // Usamos una migración destructiva
                    .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}