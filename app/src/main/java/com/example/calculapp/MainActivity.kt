package com.example.calculapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val etNumber1 = findViewById<EditText>(R.id.etNumber1)
        val etNumber2 = findViewById<EditText>(R.id.etNumber2)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val btnClear = findViewById<Button>(R.id.btnClear)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnCalculate.setOnClickListener {
            val num1Str = etNumber1.text.toString()
            val num2Str = etNumber2.text.toString()

            if (num1Str.isEmpty() || num2Str.isEmpty()) {
                tvResult.text = "Por favor, ingresa ambos números"
                return@setOnClickListener
            }

            val n1 = num1Str.toDoubleOrNull()
            val n2 = num2Str.toDoubleOrNull()

            if (n1 == null || n2 == null) {
                tvResult.text = "Entrada no válida"
                return@setOnClickListener
            }

            val suma = n1 + n2
            val resta = n1 - n2
            val mult = n1 * n2
            
            val divStr = if (n2 != 0.0) {
                (n1 / n2).toString()
            } else {
                "Error: División por cero"
            }

            val residuoStr = if (n2 != 0.0) {
                (n1 % n2).toString()
            } else {
                "N/A"
            }

            val resultado = """
                Suma: $suma
                Resta: $resta
                Multiplicación: $mult
                División: $divStr
                Residuo: $residuoStr
            """.trimIndent()

            tvResult.text = resultado
        }

        btnClear.setOnClickListener {
            etNumber1.text.clear()
            etNumber2.text.clear()
            tvResult.text = "Resultado aparecerá aquí"
        }
    }
}
