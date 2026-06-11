package com.example.movilfjonicstudio

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnClientes = findViewById<Button>(R.id.btnClientes)
        val btnProyectos = findViewById<Button>(R.id.btnProyectos)

        btnClientes.setOnClickListener {
            startActivity(Intent(this, ClientesActivity::class.java))
        }

        btnProyectos.setOnClickListener {
            startActivity(Intent(this, ProyectosActivity::class.java))
        }
    }
}