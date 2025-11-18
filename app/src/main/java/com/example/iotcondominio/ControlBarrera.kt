package com.example.iotcondominio


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class ControlBarreraActivity : AppCompatActivity() {

    private lateinit var txtEstado: TextView
    private lateinit var btnAbrir: Button
    private lateinit var btnCerrar: Button

    private var estadoActual = "CERRADA"   // Estado inicial

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_control_barrera)

        txtEstado = findViewById(R.id.txtEstadoBarrera)
        btnAbrir = findViewById(R.id.btnAbrirBarrera)
        btnCerrar = findViewById(R.id.btnCerrarBarrera)

        actualizarEstado()

        btnAbrir.setOnClickListener {
            estadoActual = "ABIERTA"
            actualizarEstado()
            Toast.makeText(this, "Barrera abierta", Toast.LENGTH_SHORT).show()

            // Aquí irá el POST a AWS más adelante
        }

        btnCerrar.setOnClickListener {
            estadoActual = "CERRADA"
            actualizarEstado()
            Toast.makeText(this, "Barrera cerrada", Toast.LENGTH_SHORT).show()

            // Aquí irá el POST a AWS más adelante
        }
    }

    private fun actualizarEstado() {
        txtEstado.text = "Estado actual: $estadoActual"
    }
}
