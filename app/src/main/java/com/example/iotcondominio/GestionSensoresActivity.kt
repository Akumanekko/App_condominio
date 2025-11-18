package com.example.iotcondominio

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import android.widget.Button
import android.widget.Toast


class GestionSensoresActivity : AppCompatActivity() {

    private lateinit var recycler: RecyclerView
    private lateinit var btnAgregar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_gestion_sensores)

        recycler = findViewById(R.id.recyclerSensores)
        btnAgregar = findViewById(R.id.btnAgregarSensor)

        recycler.layoutManager = LinearLayoutManager(this)

        // TEMPORAL — luego se cargará desde AWS
        val listaSensores = listOf(
            Sensor(1, "AA:BB:CC:01", "ACTIVO", "Llavero"),
            Sensor(2, "AA:BB:CC:02", "INACTIVO", "Tarjeta"),
            Sensor(3, "AA:BB:CC:03", "PERDIDO", "Llavero")
        )

        recycler.adapter = SensorAdapter(listaSensores)

        btnAgregar.setOnClickListener {
            Toast.makeText(this, "Agregar sensor (pendiente)", Toast.LENGTH_SHORT).show()
        }
    }}