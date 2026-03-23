package com.example.evafinal

import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private var appIniciada = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val btnComenzar = findViewById<Button>(R.id.btn_comenzar_main)
        val contenedorBienvenida = findViewById<View>(R.id.contenedor_bienvenida)
        val navHost = findViewById<View>(R.id.nav_host_fragment)

        if (savedInstanceState != null) {
            appIniciada = savedInstanceState.getBoolean("app_iniciada", false)
            if (appIniciada) {
                contenedorBienvenida.visibility = View.GONE
                navHost.visibility = View.VISIBLE
            }
        }

        btnComenzar.setOnClickListener {
            appIniciada = true
            contenedorBienvenida.visibility = View.GONE
            navHost.visibility = View.VISIBLE
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putBoolean("app_iniciada", appIniciada)
    }
}