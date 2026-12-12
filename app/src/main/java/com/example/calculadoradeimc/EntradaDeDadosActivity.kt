package com.example.calculadoradeimc

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar

class EntradaDeDadosActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_entrada_de_dados)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbarEntradaDeDados)
        setSupportActionBar(toolbar)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val edtPeso = findViewById<EditText>(R.id.edtPeso)
        val edtAltura = findViewById<EditText>(R.id.edtAltura)

        val btnCalcular = findViewById<Button>(R.id.btnCalcular)

        btnCalcular.setOnClickListener {
            val edtAltura = edtAltura.text.toString().replace(",", ".").toDouble()
            val edtPeso = edtPeso.text.toString().replace(",", ".").toDouble()

            //calculo do imc
            val imc = edtPeso / (edtAltura * edtAltura)

            //classificarImc
            fun classificarImc(imc: Double): String = when {
                imc < 18.5 -> "Abaixo do peso"
                (imc < 25.0) -> "Peso Normal"
                (imc < 30.0) -> "Sobrepeso"
                (imc < 35.0) -> "Obesidade Grau I"
                (imc < 40.0) -> "Obesidade Grau II"
                else -> "Obesidade Grau III"
            }

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra("IMC", imc)
            intent.putExtra("CLASSIFICACAO", classificarImc(imc))
            startActivity(intent)

        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }

            else -> super.onOptionsItemSelected(item)

        }
    }
}

