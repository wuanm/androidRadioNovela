package com.example.radionovelas.tarjeta

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.radionovelas.R

class TarjetaAdapter(private val listaTarjetas: List<Tarjeta>) :
    RecyclerView.Adapter<TarjetaAdapter.ViewHolder>() {


    // 1. viewholder: enlaza con los elementos del item_tarjet.xml
    class ViewHolder(itemView  : View) : RecyclerView.ViewHolder(itemView){

        val imagen: ImageView = itemView.findViewById(R.id.imageButton)
        val nombre: TextView = itemView.findViewById(R.id.textViewNombre)
        val descripcion : TextView= itemView.findViewById(R.id.textViewDescripcion)

    }
    //2 inflar la layout  de la tarjeta dibuja la tarjeta con los datos
    //nfla la vista y crea el ViewHolder (plantilla vacía)
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val vista = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarjetanovela, parent, false)
        return ViewHolder(vista)

    }
    //3. ligar datos del modelo con los elementos de la tarjeta
    // llena esa plantilla con los datos reales de la lista
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tarjeta = listaTarjetas[position]
        holder.imagen.setImageResource(tarjeta.imagen)
        holder.nombre.text =tarjeta.nombre
        holder.descripcion.text = tarjeta.descripcion
    }
  //4 cantidad de elementos en la lista
    override fun getItemCount(): Int {
        return listaTarjetas.size
    }


}