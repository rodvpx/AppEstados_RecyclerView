package com.example.recyclerestados

import android.os.Build
import android.os.Bundle
import android.view.MenuItem
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class EstadosActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_estados)

        supportActionBar?.setDisplayHomeAsUpEnabled(true)

        val estado = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("estado", Estados::class.java)
        } else {
            intent.getParcelableExtra<Estados>("estado")
        }

        if (estado != null) {
            findViewById<ImageView>(R.id.img).setImageResource(estado.img)
            findViewById<TextView>(R.id.tNome).text = estado.nome
            findViewById<TextView>(R.id.tCapital).text = "Capital: ${estado.capital}"
            findViewById<TextView>(R.id.tPopulacao).text = "População: ${estado.populacao}"
            findViewById<TextView>(R.id.tRegiao).text = "Região: ${estado.regiao}"
        }
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            android.R.id.home -> {
                supportFinishAfterTransition()
                return true
            }
        }
        return super.onOptionsItemSelected(item)
    }
}