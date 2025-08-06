package com.example.radionovelas.tarjeta

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.radionovelas.R



class TarjetaAdapter(
    // Lista con todas las novelas
    private val listaTarjetas: List<Tarjeta>,
    // Función que se ejecuta cuando el usuario hace clic en una tarjeta
    private val onItemClick: (Tarjeta) -> Unit
) : RecyclerView.Adapter<TarjetaAdapter.ViewHolder>() {

    // Guarda la posición de la tarjeta seleccionada (por defecto, ninguna)
    private var selectedPosition = RecyclerView.NO_POSITION

    // Clase que contiene las referencias a los elementos de cada tarjeta
    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val imagen: ImageView = itemView.findViewById(R.id.imageButton)       // Imagen de la tarjeta
        val nombre: TextView = itemView.findViewById(R.id.textViewNombre)     // Nombre de la novela
        val descripcion: TextView = itemView.findViewById(R.id.textViewDescripcion) // Descripción
    }

    // Inflamos el diseño XML de la tarjeta y creamos el ViewHolder
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarjetanovela, parent, false)
        return ViewHolder(vista)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tarjeta = listaTarjetas[position]

        // Asignamos texto e imagen
        holder.nombre.text = tarjeta.nombre
        holder.descripcion.text = tarjeta.descripcion
        holder.imagen.setImageResource(tarjeta.imagen)

        // Pintar si está seleccionada
        if (position == selectedPosition) {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.context, R.color.teal_200)
            )
        } else {
            holder.itemView.setBackgroundColor(
                ContextCompat.getColor(holder.itemView.context, android.R.color.transparent)
            )
        }

        holder.itemView.setOnClickListener {
            val previousPosition = selectedPosition
            selectedPosition = position

            notifyItemChanged(previousPosition)
            notifyItemChanged(selectedPosition)

            // Retrasamos un poco para que se vea el cambio de color
            holder.itemView.postDelayed({
                onItemClick(tarjeta)
            }, 300)
        }

    }


    // Cantidad de elementos que tiene la lista
    override fun getItemCount(): Int = listaTarjetas.size
}
