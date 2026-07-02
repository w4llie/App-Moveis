package com.example.checkfit

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class ResumoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resumo)

        val prefs = getSharedPreferences("Treinos", MODE_PRIVATE)

        val dias = arrayOf(
            "Segunda-Feira",
            "Terça-Feira",
            "Quarta-Feira",
            "Quinta-Feira",
            "Sexta-Feira",
            "Sábado",
            "Domingo"
        )

        var resumo = ""

        for (dia in dias) {
            val treino = prefs.getString(dia, "")
            if (!treino.isNullOrEmpty()) {
                resumo += "$dia\n"
                resumo += "$treino\n\n"
            } else {
                resumo += "$dia\n"
                resumo += "Nenhum treino cadastrado.\n\n"
            }
        }

        val txtResumo = findViewById<TextView>(R.id.txtResumo)
        txtResumo.text = resumo

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

    }
}