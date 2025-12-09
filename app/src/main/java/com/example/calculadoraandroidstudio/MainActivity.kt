package com.example.calculadoraandroidstudio

import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    // 1. DECLARACIÓN DE VARIABLES DE ESTADO Y VISTAS (Paso 1)
    private lateinit var tv_numero1: TextView // Visor superior (Operación)
    private lateinit var tv_numero2: TextView // Visor inferior (Entrada/Resultado)

    private var operacionActual: Int = 0 // 0: Ninguna, 1: Suma, 2: Resta, 3: Mult, 4: Div
    private var numero1: Double = 0.0 // Almacena el primer operando

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        // 2. INICIALIZACIÓN DE VISTAS (Paso 1)
        tv_numero1 = findViewById(R.id.tv_numero1)
        tv_numero2 = findViewById(R.id.tv_numero2)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }

    // 3. FUNCIÓN PARA DÍGITOS
    fun presionarDigito(view: View) {
        val digito = (view as Button).text.toString()
        val textoActual = tv_numero2.text.toString()

        if (textoActual == "0" || textoActual == "Error") {
            tv_numero2.text = digito
        } else {
            if (digito == "." && textoActual.contains(".")) {
                return
            }
            tv_numero2.append(digito)
        }
    }

    // 4. FUNCIÓN PARA OPERACIONES (+, -, *, /)
    fun onClickOperacion(view: View) {
        val num2Str = tv_numero2.text.toString()
        if (num2Str.isEmpty() || num2Str == "Error") return

        numero1 = num2Str.toDouble()

        val operacionSimbolo: String
        when (view.id) {
            R.id.btn_sumar -> { operacionActual = 1; operacionSimbolo = "+" }
            R.id.btn_restar -> { operacionActual = 2; operacionSimbolo = "-" }
            R.id.btn_multiplicar -> { operacionActual = 3; operacionSimbolo = "*" }
            R.id.btn_dividir -> { operacionActual = 4; operacionSimbolo = "/" }
            else -> return
        }

        tv_numero1.text = "$num2Str $operacionSimbolo"
        tv_numero2.text = ""
    }

    // 5. FUNCIÓN PARA IGUAL (=)
    fun onClickEqual(view: View) {
        val num2 = tv_numero2.text.toString().toDoubleOrNull() ?: return
        var resultado: Double = 0.0

        when (operacionActual) {
            1 -> resultado = numero1 + num2
            2 -> resultado = numero1 - num2
            3 -> resultado = numero1 * num2
            4 -> {
                if (num2 == 0.0) {
                    tv_numero2.text = "Error"
                    tv_numero1.text = ""
                    operacionActual = 0
                    return
                }
                resultado = numero1 / num2
            }
            else -> return
        }

        tv_numero2.text = resultado.toString()
        tv_numero1.text = ""
        operacionActual = 0
    }

    // 6. FUNCIÓN PARA BORRAR (C)
    fun onClickClear(view: View) {
        tv_numero1.text = ""
        tv_numero2.text = "0"
        numero1 = 0.0
        operacionActual = 0
    }
}