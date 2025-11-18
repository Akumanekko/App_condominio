package com.example.iotcondominio

import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class ConexionDbHelper(context: Context)
    : SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    override fun onCreate(db: SQLiteDatabase) {

        // TABLA USUARIOS
        db.execSQL("""
            CREATE TABLE usuarios (
                id_usuario INTEGER PRIMARY KEY AUTOINCREMENT,
                nombre TEXT,
                apellido TEXT,
                email TEXT
            )
        """)

        // TABLA DEPARTAMENTOS
        db.execSQL("""
            CREATE TABLE departamentos (
                id_departamento INTEGER PRIMARY KEY AUTOINCREMENT,
                numero TEXT,
                torre TEXT,
                propietario TEXT
            )
        """)

        // TABLA SENSORES
        db.execSQL("""
            CREATE TABLE sensores (
                id_sensor INTEGER PRIMARY KEY AUTOINCREMENT,
                codigo_sensor TEXT,
                estado TEXT,
                id_departamento INTEGER,
                tipo TEXT,
                fecha_alta TEXT,
                fecha_baja TEXT,
                FOREIGN KEY(id_departamento) REFERENCES departamentos(id_departamento)
            )
        """)

        // TABLA REGISTROS
        db.execSQL("""
            CREATE TABLE registros (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                fecha TEXT,
                hora TEXT,
                acceso TEXT,
                id_usuario INTEGER,
                FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario)
            )
        """)

        // TABLA EVENTOS ACCESO
        db.execSQL("""
            CREATE TABLE eventos_acceso (
                id_evento INTEGER PRIMARY KEY AUTOINCREMENT,
                id_sensor INTEGER,
                id_usuario INTEGER,
                tipo_evento TEXT,
                fecha_hora TEXT,
                resultado TEXT,
                FOREIGN KEY(id_sensor) REFERENCES sensores(id_sensor),
                FOREIGN KEY(id_usuario) REFERENCES usuarios(id_usuario)
            )
        """)
    }

    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS eventos_acceso")
        db.execSQL("DROP TABLE IF EXISTS registros")
        db.execSQL("DROP TABLE IF EXISTS sensores")
        db.execSQL("DROP TABLE IF EXISTS departamentos")
        db.execSQL("DROP TABLE IF EXISTS usuarios")
        onCreate(db)
    }

    companion object {
        private const val DATABASE_NAME = "condominio.db"
        private const val DATABASE_VERSION = 1
    }
}
