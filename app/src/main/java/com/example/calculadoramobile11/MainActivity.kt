package com.example.calculadoramobile11

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.calculadoramobile11.Model.Calculadora

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.dtn_num1)
        val num2 = findViewById<EditText>(R.id.dtn_num2)
        val btnSoma = findViewById<Button>(R.id.btn_soma)
        val btnSub = findViewById<Button>(R.id.btn_sub)
        val btnDivisao = findViewById<Button>(R.id.btn_divisao)
        val btnMulti = findViewById<Button>(R.id.btn_multi)

        val txvResultado = findViewById<TextView>(R.id.txn_resultado)

        val Calc = Calculadora()

        btnSoma.setOnClickListener {
            Calc.Num1 = num1.text.toString().toFloat()
            Calc.Num2 = num1.text.toString().toFloat()
            txvResultado.text = "${Calc.Soma()}"
        }

        btnSub.setOnClickListener {
            Calc.Num1 = num1.text.toString().toFloat()
            Calc.Num2 = num1.text.toString().toFloat()
            txvResultado.text = "${Calc.Subtracao()}"
        }

        btnDivisao.setOnClickListener {
            Calc.Num1 = num1.text.toString().toFloat()
            Calc.Num2 = num1.text.toString().toFloat()
            txvResultado.text = "${Calc.Divisao()}"
        }

        btnMulti.setOnClickListener {
            Calc.Num1 = num1.text.toString().toFloat()
            Calc.Num2 = num1.text.toString().toFloat()
            txvResultado.text = "${Calc.Multiplicacao()}"
        }
        }
    }
