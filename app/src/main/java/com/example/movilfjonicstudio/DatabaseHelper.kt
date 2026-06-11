package com.example.movilfjonicstudio

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, "fjonic_nueva.db", null, 1) {

    override fun onCreate(db: SQLiteDatabase) {

        db.execSQL(
            """
            CREATE TABLE clientes(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombreContacto TEXT,
                correo TEXT,
                empresa TEXT,
                nombreEmpresa TEXT,
                objetivo TEXT,
                presupuesto TEXT
            )
            """.trimIndent()
        )

        db.execSQL(
            """
            CREATE TABLE proyectos(
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                nombreProyecto TEXT,
                clienteAsociado TEXT,
                tipoProyecto TEXT,
                prioridad TEXT,
                liderProyecto TEXT,
                fechaEntrega TEXT,
                presupuesto TEXT,
                estado TEXT,
                descripcion TEXT
            )
            """.trimIndent()
        )
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {}
}