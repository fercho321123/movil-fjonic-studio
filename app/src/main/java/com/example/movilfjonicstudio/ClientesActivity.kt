package com.example.movilfjonicstudio

import android.content.ContentValues
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ClientesActivity : AppCompatActivity() {

    private lateinit var dbHelper: DatabaseHelper

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_clientes)

        dbHelper = DatabaseHelper(this)

        val btnRegistrar =
            findViewById<Button>(R.id.btnRegistrarCliente)

        val btnVerClientes =
            findViewById<Button>(R.id.btnVerClientes)

        btnRegistrar.setOnClickListener {

            val db = dbHelper.writableDatabase

            val values = ContentValues()

            values.put(
                "nombreContacto",
                findViewById<EditText>(R.id.etNombreContacto)
                    .text.toString()
            )

            values.put(
                "correo",
                findViewById<EditText>(R.id.etCorreo)
                    .text.toString()
            )

            values.put(
                "empresa",
                findViewById<EditText>(R.id.etEmpresa)
                    .text.toString()
            )

            values.put(
                "nombreEmpresa",
                findViewById<EditText>(R.id.etNombreEmpresa)
                    .text.toString()
            )

            values.put(
                "objetivo",
                findViewById<EditText>(R.id.etObjetivo)
                    .text.toString()
            )

            values.put(
                "presupuesto",
                findViewById<EditText>(R.id.etPresupuesto)
                    .text.toString()
            )

            db.insert(
                "clientes",
                null,
                values
            )

            Toast.makeText(
                this,
                "Cliente guardado correctamente",
                Toast.LENGTH_LONG
            ).show()
        }

        btnVerClientes.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    ConsultarClientesActivity::class.java
                )
            )

        }
    }
}