package com.example.cartaodevisitas

import android.content.Intent
import android.net.Uri
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class DetalhesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        val nome = intent.getStringExtra("NOME")
        val txtSaudacao = findViewById<TextView>(R.id.txtSaudacao)
        val btnTelefone = findViewById<Button>(R.id.btnTelefone)
        val btnEmail = findViewById<Button>(R.id.btnEmail)
        val btnLinkedin = findViewById<Button>(R.id.btnLinkedin)
        val btnPartilhar = findViewById<Button>(R.id.btnPartilhar)

        txtSaudacao.text = "Sobre $nome"

        // Intent Implícita - Telefone
        btnTelefone.setOnClickListener {
            val uri = Uri.parse("tel:085996562366")
            val intent = Intent(Intent.ACTION_DIAL, uri)
            startActivity(intent)
        }

        // Intent Implícita - E-mail
        btnEmail.setOnClickListener {
            val uri = Uri.parse("mailto:ilnara.oliveira@estudante.iftm.edu.br")
            val intent = Intent(Intent.ACTION_SENDTO, uri)
            intent.putExtra(Intent.EXTRA_SUBJECT, "Contato profissional")
            startActivity(intent)
        }

        // Intent Implícita - LinkedIn / Site
        btnLinkedin.setOnClickListener {
            val uri = Uri.parse("https://www.linkedin.com/in/ilnara-oliveira-21267b201/")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }

        // Intent Implícita - Partilhar
        btnPartilhar.setOnClickListener {
            val compartilharTexto = "Contato de $nome\n📞 (38) 99999-9999\n✉️ ilnara.oliveira@estudante.iftm.edu.br"
            val intent = Intent(Intent.ACTION_SEND)
            intent.type = "text/plain"
            intent.putExtra(Intent.EXTRA_TEXT, compartilharTexto)
            startActivity(Intent.createChooser(intent, "Partilhar com:"))
        }
    }
}
