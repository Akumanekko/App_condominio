package com.example.iotcondominio

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ModificarSensorActivity : AppCompatActivity() {

    private lateinit var txtId: EditText
    private lateinit var txtCodigo: EditText
    private lateinit var btnActivo: Button
    private lateinit var btnInactivo: Button
    private lateinit var btnPerdido: Button
    private lateinit var btnBloqueado: Button

    private var idSensor: Int = 0
    private var codigoSensor: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_modificar_sensor)

        // Vincular XML
        txtId = findViewById(R.id.txtid)
        txtCodigo = findViewById(R.id.txtsensormod)
        btnActivo = findViewById(R.id.btn_activo)
        btnInactivo = findViewById(R.id.btninac)
        btnPerdido = findViewById(R.id.button2)
        btnBloqueado = findViewById(R.id.button)

        // Recibir datos del intent
        idSensor = intent.getIntExtra("id_sensor", 0)
        codigoSensor = intent.getStringExtra("codigo_sensor") ?: ""

        // Mostrar datos
        txtId.setText(idSensor.toString())
        txtCodigo.setText(codigoSensor)

        // ACCIONES DE BOTONES
        btnActivo.setOnClickListener { actualizarEstado("ACTIVO") }
        btnInactivo.setOnClickListener { actualizarEstado("INACTIVO") }
        btnPerdido.setOnClickListener { actualizarEstado("PERDIDO") }
        btnBloqueado.setOnClickListener { actualizarEstado("BLOQUEADO") }
    }

    private fun actualizarEstado(nuevoEstado: String) {

        if (idSensor == 0) {
            Toast.makeText(this, "Error: ID inválido", Toast.LENGTH_SHORT).show()
            return
        }

        val db = ConexionDbHelper(this).writableDatabase
        val sql = """
            UPDATE sensores 
            SET estado = '$nuevoEstado'
            WHERE id_sensor = $idSensor
        """

        db.execSQL(sql)
        db.close()

        Toast.makeText(this, "Estado cambiado a $nuevoEstado", Toast.LENGTH_SHORT).show()

        finish() // cerrar actividad
    }
}
