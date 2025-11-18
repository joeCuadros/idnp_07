package com.idnp2025b.lab07

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class EdificacionAdapter(private val edificacionList: MutableList<Edificacion>) :
    RecyclerView.Adapter<EdificacionAdapter.EdificacionViewHolder>() {

    private val edificacionListFull = ArrayList(edificacionList)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): EdificacionViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_edificacion, parent, false)
        return EdificacionViewHolder(view)
    }

    override fun onBindViewHolder(holder: EdificacionViewHolder, position: Int) {
        val edificacion = edificacionList[position]
        holder.bind(edificacion)
    }

    override fun getItemCount(): Int = edificacionList.size

    // Método para filtrar la lista
    fun filter(text: String) {
        edificacionList.clear()

        if (text.isEmpty()) {
            edificacionList.addAll(edificacionListFull)
        } else {
            val filterPattern = text.lowercase().trim()

            edificacionListFull.forEach { edificacion ->
                // Filtrar por título, categoría o descripción
                if (edificacion.titulo.lowercase().contains(filterPattern) ||
                    edificacion.categoria.lowercase().contains(filterPattern) ||
                    edificacion.descripcion.lowercase().contains(filterPattern)
                ) {
                    edificacionList.add(edificacion)
                }
            }
        }
        notifyDataSetChanged()
    }

    class EdificacionViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        private val imageViewEdificio: ImageView = itemView.findViewById(R.id.imageViewEdificio)
        private val textViewTitulo: TextView = itemView.findViewById(R.id.textViewTitulo)
        private val textViewCategoria: TextView = itemView.findViewById(R.id.textViewCategoria)
        private val textViewDescripcion: TextView = itemView.findViewById(R.id.textViewDescripcion)

        fun bind(edificacion: Edificacion) {
            textViewTitulo.text = edificacion.titulo
            textViewCategoria.text = edificacion.categoria
            textViewDescripcion.text = edificacion.descripcion
            imageViewEdificio.setImageResource(edificacion.imagenResId)
        }
    }
}