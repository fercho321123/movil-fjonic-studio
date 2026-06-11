package com.example.movilfjonicstudio

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.ListView
import androidx.appcompat.app.AppCompatActivity

class ConsultarClientesActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper
    private lateinit var listaClientes: ListView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_consultar_clientes)

        listaClientes = findViewById(R.id.listaClientes)

        dbHelper = DatabaseHelper(this)

        cargarClientes()
    }

    private fun cargarClientes() {

        val lista = mutableListOf<String>()

        val db = dbHelper.readableDatabase

        val cursor = db.rawQuery(
            "SELECT nombreContacto, correo FROM clientes",
            null
        )

        while (cursor.moveToNext()) {

            val nombre = cursor.getString(0)
            val correo = cursor.getString(1)

            lista.add(
                "Nombre: $nombre\nCorreo: $correo"
            )
        }

        cursor.close()

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_list_item_1,
            lista
        )

        listaClientes.adapter = adapter
    }
}