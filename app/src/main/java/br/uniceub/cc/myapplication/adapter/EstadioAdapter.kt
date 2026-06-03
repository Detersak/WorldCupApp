package br.uniceub.cc.myapplication.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.uniceub.cc.myapplication.R
import br.uniceub.cc.myapplication.dataclasses.Estadio

class EstadioAdapter(
    private val lista: List<Estadio>,
    private val aoClicar: (Estadio) -> Unit
) : RecyclerView.Adapter<EstadioAdapter.EstadioViewHolder>() {

    class EstadioViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val txtNome: TextView = view.findViewById(R.id.txtNomeItem)
        val txtLocal: TextView = view.findViewById(R.id.txtLocalItem)
        val txtCapacidade: TextView = view.findViewById(R.id.txtCapacidadeItem)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EstadioViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_estadio, parent, false)
        return EstadioViewHolder(view)
    }

    override fun onBindViewHolder(holder: EstadioViewHolder, position: Int) {
        val estadio = lista[position]
        holder.txtNome.text = estadio.nomeEstadio
        holder.txtLocal.text = estadio.local
        holder.txtCapacidade.text = "Capacidade: ${estadio.capacidade}"

        // Configura o clique no item para abrir os detalhes
        holder.itemView.setOnClickListener { aoClicar(estadio) }
    }

    override fun getItemCount() = lista.size
}