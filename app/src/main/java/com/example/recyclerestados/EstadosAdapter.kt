package com.example.recyclerestados

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EstadosAdapter(private val context: Context,
                     private val estados: List<Estados>?,
                     private val onClickListener: EstadosOnClickListener
): RecyclerView.Adapter<EstadosAdapter.EstadosViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstadosViewHolder {
        val view = LayoutInflater.from(context).inflate(R.layout.adapter_estados, parent, false)
        return EstadosViewHolder(view)
    }

    override fun getItemCount(): Int = estados!!.size

    override fun onBindViewHolder(holder: EstadosViewHolder, position: Int) {
        val estado = estados!![position]

        holder.tNome.text = estado.nome
        holder.img.setImageResource(estado.img)

        holder.itemView.setOnClickListener {
            onClickListener.onClickEstado(holder, position)
        }
    }

    class EstadosViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tNome: TextView = itemView.findViewById(R.id.tNome)
        val img: ImageView = itemView.findViewById(R.id.img)
    }

    interface EstadosOnClickListener {
        fun onClickEstado(holder: EstadosViewHolder, idx: Int)
    }
}