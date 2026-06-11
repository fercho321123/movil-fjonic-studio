package com.example.movilfjonicstudio

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.Spinner
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ProyectosActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_proyectos)

        val spinner =
            findViewById<Spinner>(R.id.spEstado)

        val estados = arrayOf(
            "Pendiente",
            "Parcial",
            "Pagado"
        )

        val adapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_dropdown_item,
            estados
        )

        spinner.adapter = adapter

        val btnCrear =
            findViewById<Button>(R.id.btnCrearProyecto)

        btnCrear.setOnClickListener {

            Toast.makeText(
                this,
                "Proyecto creado correctamente",
                Toast.LENGTH_LONG
            ).show()

        }
    }
}