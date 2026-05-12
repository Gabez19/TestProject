package com.example.testproject

import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var txtStatus: TextView
    private lateinit var btnProcessar: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        txtStatus = findViewById<TextView>(R.id.txtStatus)
        btnProcessar = findViewById<Button>(R.id.btnProcessar)

        btnProcessar.setOnClickListener {
            txtStatus.text = "Processando..."
            Thread {
                val processador = Processador()
                val resultado = processador.processar()
                runOnUiThread {
                    txtStatus.text = resultado
                }
            }.start()
        }
    }
}