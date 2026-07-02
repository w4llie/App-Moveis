package com.example.checkfit

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val btnSegunda = findViewById<Button>(R.id.btnSegunda)

        btnSegunda.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Segunda-Feira")
            startActivity(intent)
        }

        val btnTerca = findViewById<Button>(R.id.btnTerca)

        btnTerca.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Terça-Feira")
            startActivity(intent)
        }

        val btnQuarta = findViewById<Button>(R.id.btnQuarta)

        btnQuarta.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Quarta-Feira")
            startActivity(intent)
        }

        val btnQuinta = findViewById<Button>(R.id.btnQuinta)

        btnQuinta.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Quinta-Feira")
            startActivity(intent)
        }

        val btnSexta = findViewById<Button>(R.id.btnSexta)

        btnSexta.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Sexta-Feira")
            startActivity(intent)
        }

        val btnSabado = findViewById<Button>(R.id.btnSabado)

        btnSabado.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Sábado")
            startActivity(intent)
        }

        val btnDomingo = findViewById<Button>(R.id.btnDomingo)

        btnDomingo.setOnClickListener {
            val intent = Intent(this, ExerciciosActivity::class.java)
            intent.putExtra("dia", "Domingo")
            startActivity(intent)
        }

        val btnResumo = findViewById<Button>(R.id.btnResumo)

        btnResumo.setOnClickListener {
            val intent = Intent(this, ResumoActivity::class.java)
            startActivity(intent)
        }

    }
}