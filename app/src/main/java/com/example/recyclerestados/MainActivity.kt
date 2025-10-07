package com.example.recyclerestados

import android.annotation.SuppressLint
import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.Window
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class MainActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private var estados: List<Estados>? = emptyList()
    private lateinit var adapter: EstadosAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        window.requestFeature(Window.FEATURE_ACTIVITY_TRANSITIONS)
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val toolbar: Toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)
        estados = Estados.EstadosData.getEstados()
        adapter = EstadosAdapter(this, estados, onClickEstados())
        recyclerView.adapter = adapter
    }

    private fun onClickEstados(): EstadosAdapter.EstadosOnClickListener {
        return object: EstadosAdapter.EstadosOnClickListener {
            @SuppressLint("RestrictedApi")
            override fun onClickEstado(holder: EstadosAdapter.EstadosViewHolder, idx: Int) {
                val estado = estados?.getOrNull(idx) ?: return
                val context = holder.itemView.context

                val intent = Intent(context, EstadosActivity::class.java)
                intent.putExtra("estado", estado)

                val key = getString(R.string.transition_key)
                val img: ImageView = holder.img
                val opts = ActivityOptions.makeSceneTransitionAnimation(
                    this@MainActivity,
                    img,
                    key
                )

                startActivity(intent, opts.toBundle())
            }
        }
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_exemplo_recycler_view, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_linear_layout -> {
                recyclerView.layoutManager = LinearLayoutManager(this)
                true
            }
            R.id.action_grid_layout -> {
                recyclerView.layoutManager = GridLayoutManager(this, 2)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}