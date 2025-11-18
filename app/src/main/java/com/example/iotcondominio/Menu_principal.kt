package com.example.iotcondominio


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_principal)

        val btnSensores = findViewById<Button>(R.id.btnGestionSensores)
        val btnHistorial = findViewById<Button>(R.id.btnHistorial)
        val btnBarrera = findViewById<Button>(R.id.btnControlBarrera)

        btnSensores.setOnClickListener {
            val i = Intent(this, GestionSensoresActivity::class.java)
            startActivity(i)
        }

        btnHistorial.setOnClickListener {
            val i = Intent(this, HistorialActivity::class.java)
            startActivity(i)
        }

        btnBarrera.setOnClickListener {
            val i = Intent(this, ControlBarreraActivity::class.java)
            startActivity(i)
        }
    }
}
