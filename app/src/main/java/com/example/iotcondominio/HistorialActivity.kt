package com.example.iotcondominio

import android.os.Bundle
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class HistorialActivity : AppCompatActivity() {

    private lateinit var lista: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_historial)

        lista = findViewById(R.id.lista)

        // Datos de prueba (después los sacas de API / BD)
        val eventos = listOf(
            EventoAcceso(1, 2, 5, "Ingreso", "2025-11-12", "14:23", "Permitido"),
            EventoAcceso(2, 3, 5, "Salida", "2025-11-12", "16:10", "Permitido"),
            EventoAcceso(3, 1, 4, "Intento", "2025-11-13", "09:45", "Denegado")
        )

        }
}
