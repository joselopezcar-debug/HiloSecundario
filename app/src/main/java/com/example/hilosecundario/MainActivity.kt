package com.example.hilosecundario

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {
    private lateinit var btnIniciar:Button
    private lateinit var txtEstado: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        btnIniciar = findViewById(R.id.btnIniciar)
        txtEstado = findViewById(R.id.txtEstado)

        // Hilo secundario
        Thread {
            for (i in 1..5) {
                Thread.sleep(1000)
            }

            runOnUiThread {
                txtEstado.text = "Proceso finalizado"
            }
        }.start()
    }
}