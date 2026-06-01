package com.example.calculapp

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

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

        val etNumber1 = findViewById<TextInputEditText>(R.id.etNumber1)
        val etNumber2 = findViewById<TextInputEditText>(R.id.etNumber2)
        val btnPlus = findViewById<MaterialButton>(R.id.btnPlus)
        val btnMinus = findViewById<MaterialButton>(R.id.btnMinus)
        val btnMultiply = findViewById<MaterialButton>(R.id.btnMultiply)
        val btnDivide = findViewById<MaterialButton>(R.id.btnDivide)
        val btnModulo = findViewById<MaterialButton>(R.id.btnModulo)
        val btnEqual = findViewById<MaterialButton>(R.id.btnEqual)
        val btnClear = findViewById<MaterialButton>(R.id.btnClear)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        fun performCalculation(operation: String? = null) {
            val num1Str = etNumber1.text.toString()
            val num2Str = etNumber2.text.toString()

            if (num1Str.isEmpty() || num2Str.isEmpty()) {
                tvResult.text = getString(R.string.error_empty_fields)
                return
            }

            val n1 = num1Str.toDoubleOrNull()
            val n2 = num2Str.toDoubleOrNull()

            if (n1 == null || n2 == null) {
                tvResult.text = getString(R.string.error_invalid_input)
                return
            }

            val resultText = when (operation) {
                "+" -> getString(R.string.label_sum, (n1 + n2).toString())
                "-" -> getString(R.string.label_sub, (n1 - n2).toString())
                "*" -> getString(R.string.label_mult, (n1 * n2).toString())
                "/" -> if (n2 != 0.0) getString(R.string.label_div, (n1 / n2).toString()) else getString(R.string.error_division_zero)
                "%" -> if (n2 != 0.0) getString(R.string.label_mod, (n1 % n2).toString()) else "N/A"
                else -> {
                    // Operación por defecto (Todos los resultados)
                    val suma = n1 + n2
                    val resta = n1 - n2
                    val mult = n1 * n2
                    val divStr = if (n2 != 0.0) (n1 / n2).toString() else getString(R.string.error_division_zero)
                    val residuoStr = if (n2 != 0.0) (n1 % n2).toString() else "N/A"

                    StringBuilder().apply {
                        append(getString(R.string.label_sum, suma.toString())).append("\n")
                        append(getString(R.string.label_sub, resta.toString())).append("\n")
                        append(getString(R.string.label_mult, mult.toString())).append("\n")
                        append(getString(R.string.label_div, divStr)).append("\n")
                        append(getString(R.string.label_mod, residuoStr))
                    }.toString()
                }
            }

            tvResult.text = resultText
        }

        btnPlus.setOnClickListener { performCalculation("+") }
        btnMinus.setOnClickListener { performCalculation("-") }
        btnMultiply.setOnClickListener { performCalculation("*") }
        btnDivide.setOnClickListener { performCalculation("/") }
        btnModulo.setOnClickListener { performCalculation("%") }
        btnEqual.setOnClickListener { performCalculation() }

        btnClear.setOnClickListener {
            etNumber1.text?.clear()
            etNumber2.text?.clear()
            tvResult.text = getString(R.string.hint_result)
        }
    }
}
