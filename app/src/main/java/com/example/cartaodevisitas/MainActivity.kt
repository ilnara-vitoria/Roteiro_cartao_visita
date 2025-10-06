package com.example.cartaodevisitas

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val txtNome = findViewById<TextView>(R.id.txtNome)
        val btnVerDetalhes = findViewById<Button>(R.id.btnVerDetalhes)

        btnVerDetalhes.setOnClickListener {
            val intent = Intent(this, DetalhesActivity::class.java)
            intent.putExtra("NOME", txtNome.text.toString())
            startActivity(intent)
        }
    }
}
