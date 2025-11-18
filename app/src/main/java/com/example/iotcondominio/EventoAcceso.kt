package com.example.iotcondominio

import java.text.SimpleDateFormat
import java.util.*

data class EventoAcceso(
    val id_evento: Int,
    val id_sensor: Int?,
    val id_usuario: Int?,
    val tipo_evento: String,
    val fecha: String,
    val hora: String,
    val resultado: String
)

/* ---- FUNCIONES PARA FECHA Y HORA REAL ---- */

fun obtenerFechaActual(): String {
    val sdf = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
    return sdf.format(Date())
}

fun obtenerHoraActual(): String {
    val sdf = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
    return sdf.format(Date())
}

