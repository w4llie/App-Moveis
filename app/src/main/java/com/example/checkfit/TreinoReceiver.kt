package com.example.checkfit

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.widget.Toast

class TreinoReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val action = intent?.action

        if (action == "TREINO_SALVO") {
            Toast.makeText(context, "Treino salvo com sucesso!", Toast.LENGTH_SHORT).show()
        }

        if (action == "TREINO_APAGADO") {
            Toast.makeText(context, "Treino apagado!", Toast.LENGTH_SHORT).show()
        }
    }
}