package com.example.evafinal.ui.adapters

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.evafinal.data.local.VideojuegoEntity
import com.example.evafinal.databinding.ItemVideojuegoBinding


 //Con el adapter nos encargaremos de transformar la lista de datos

class VideojuegoAdapter(private val onVideojuegoClick: (Int) -> Unit) :
    ListAdapter<VideojuegoEntity, VideojuegoAdapter.VideojuegoViewHolder>(VideojuegoDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VideojuegoViewHolder {
        // Inflamos el layout item_videojuego.xml mediante ViewBinding
        val binding = ItemVideojuegoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return VideojuegoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: VideojuegoViewHolder, position: Int) {
        // Vinculamos los datos del videojuego en la posición actual con el ViewHolder
        holder.bind(getItem(position))
    }

    /**
     * ViewHolder: Contiene las referencias a las vistas de un solo elemento de la lista.
     */
    inner class VideojuegoViewHolder(private val binding: ItemVideojuegoBinding) :
        RecyclerView.ViewHolder(binding.root) {

        fun bind(videojuego: VideojuegoEntity) {
            binding.nombreVideojuego.text = videojuego.nombre
            binding.fechaVideojuego.text = "Lanzamiento: ${videojuego.fechaLanzamiento}"

            // Cargamos la imagen usando la librería Glide
            Glide.with(binding.root.context)
                .load(videojuego.imagenUrl)
                .placeholder(android.R.drawable.ic_menu_gallery)
                .into(binding.imagenVideojuego)

            // Configuramos para poder ir a los detalles de los videojuegos
            binding.root.setOnClickListener {
                onVideojuegoClick(videojuego.id)
            }
        }
    }
    // Generaremos la Clase para comparar los elementos de la lista
    class VideojuegoDiffCallback : DiffUtil.ItemCallback<VideojuegoEntity>() {
        override fun areItemsTheSame(oldItem: VideojuegoEntity, newItem: VideojuegoEntity): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: VideojuegoEntity, newItem: VideojuegoEntity): Boolean {
            return oldItem == newItem
        }
    }
}