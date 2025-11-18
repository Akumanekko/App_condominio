package com.example.iotcondominio

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat // Necesario para obtener colores de forma segura

class MainActivity : AppCompatActivity() {

    // Se declaran las variables para los TextViews
    private lateinit var textViewCodigo: TextView
    private lateinit var textViewEstado: TextView
    private lateinit var textViewTipo: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Establece el layout activity_main.xml como la vista de la actividad
        setContentView(R.layout.activity_sensor_adapter)

        // 1. Encontrar los TextViews por su ID
        textViewCodigo = findViewById(R.id.textView5)
        textViewEstado = findViewById(R.id.textesta)
        textViewTipo = findViewById(R.id.texttip)

        // 2. Cargar los datos de ejemplo (o datos reales desde una fuente)
        val codigo = "987654321"
        // Prueba cambiando este valor a "ACTIVO", "INACTIVO", "PERDIDO", o "BLOQUEADO"
        val estado = "PERDIDO"
        val tipo = "Tarjeta" // Tarjeta o Llavero

        // 3. Asignar los datos a los TextViews
        textViewCodigo.text = codigo
        textViewEstado.text = "ESTADO: $estado"
        textViewTipo.text = "TIPO: $tipo"

        // 4. Lógica para cambiar el color del estado dinámicamente
        // Nota: Asume que tienes estos IDs de color definidos en res/values/colors.xml


    }
}
