package com.example.checkfit

import android.content.Intent
import android.content.IntentFilter
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class ExerciciosActivity : AppCompatActivity() {

    private val receiver = TreinoReceiver()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exercicios)

        val filtro = IntentFilter("TREINO_SALVO")
        filtro.addAction("TREINO_APAGADO")
        registerReceiver(receiver, filtro)

        val prefs = getSharedPreferences("Treinos", MODE_PRIVATE)

        val dia = intent.getStringExtra("dia")
        val txtDia = findViewById<TextView>(R.id.txtDia)
        txtDia.text = dia

        val edtTreino = findViewById<EditText>(R.id.edtTreino)
        val treinoSalvo = prefs.getString(dia, "")
        edtTreino.setText(treinoSalvo)

        val btnLimpar = findViewById<Button>(R.id.btnLimpar)

        btnLimpar.setOnClickListener {
            edtTreino.setText("")
            prefs.edit()
                .remove(dia)
                .apply()
            val intent = Intent("TREINO_APAGADO")
            sendBroadcast(intent)
        }

        val btnSalvar = findViewById<Button>(R.id.btnSalvar)

        btnSalvar.setOnClickListener {
            val treino = edtTreino.text.toString()
            prefs.edit()
                .putString(dia, treino)
                .apply()
            val intent = Intent("TREINO_SALVO")
            sendBroadcast(intent)
        }

        val btnVoltar = findViewById<Button>(R.id.btnVoltar)

        btnVoltar.setOnClickListener {
            finish()
        }

    }

    override fun onDestroy() {
        super.onDestroy()
        unregisterReceiver(receiver)
    }
}