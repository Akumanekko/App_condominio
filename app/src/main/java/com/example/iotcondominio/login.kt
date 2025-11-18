package com.example.iotcondominio


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class Login : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login) // Asegúrate que tu XML se llame activity_login.xml

        // Referencias a la vista
        val inputEmail = findViewById<EditText>(R.id.input_gmail)
        val inputPassword = findViewById<EditText>(R.id.input_contraseña)
        val btnLogin = findViewById<Button>(R.id.btn_login)

        btnLogin.setOnClickListener {

            val email = inputEmail.text.toString().trim()
            val pass = inputPassword.text.toString().trim()

            // Validaciones simples
            if (email.isEmpty()) {
                Toast.makeText(this, "Ingresa el correo", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (pass.isEmpty()) {
                Toast.makeText(this, "Ingresa la contraseña", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Aquí más adelante conectaremos con AWS
            // Por ahora solo simulo “login correcto”
            Toast.makeText(this, "Login correcto", Toast.LENGTH_SHORT).show()

            // Enviar a HomeActivity
            val intent = Intent(this, HomeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
