package com.example.calculadoradeimc

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.appbar.MaterialToolbar
import java.util.Locale

class ResultadoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_resultado)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val toolbarResultado = findViewById<MaterialToolbar>(R.id.toolbarResultado)
        setSupportActionBar(toolbarResultado)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.setDisplayShowHomeEnabled(true)

        val tvResultado = findViewById<TextView>(R.id.tvResultado)
        val tvClassificacao = findViewById<TextView>(R.id.tvClassificacao)
        val btnCalcularNovamente = findViewById< Button>(R.id.btnCalcularNovamente)

        val imcResultado = intent.getDoubleExtra("IMC", 0.0)
        val classiResultado = intent.getStringExtra("CLASSIFICACAO")

        tvResultado.text = String.format(Locale.US, "%.2f", imcResultado)
        tvClassificacao.text = classiResultado.toString()

        btnCalcularNovamente.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when(item.itemId){
            android.R.id.home -> {
                finish()
                true
            }

            else -> onOptionsItemSelected(item)

        }
    }

}