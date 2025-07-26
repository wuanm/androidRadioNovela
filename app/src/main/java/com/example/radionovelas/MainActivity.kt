package com.example.radionovelas

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.radionovelas.basedatos.AppDatabase
import com.example.radionovelas.tarjeta.Tarjeta
import com.example.radionovelas.tarjeta.TarjetaAdapter
import com.example.radionovelas.R
import com.example.radionovelas.auxiliar.RepositorioNovelas
import com.example.radionovelas.basedatos.novelaDao
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    //recicler
    private lateinit var recyclerView : RecyclerView
    private lateinit var adapter : TarjetaAdapter
    private lateinit var listaTarjetas : List<Tarjeta>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)


        // 1 inicializamos RecyclerView
        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)


        //base de datos-----------------------------------------
        val repositorio = RepositorioNovelas(this)
        //repositorio.insertarNovela(nombre="Kaliman",descripcion="Valle de los vampiros",imagen=R.drawable.vallevampiros)
        //repositorio.insertarNovela(nombre="Kaliman",descripcion="Lobos humanos",imagen=R.drawable.lobo)
        //repositorio.insertarNovela(nombre="Kaliman",descripcion="Profandadores de Tumbas",imagen=R.drawable.tumbas)


     //usamos lifecycleScope para que se ejecute en un hilo separado como funcion anciclona
    lifecycleScope.launch {
        //repositorio.insertarNovela(nombre="Kaliman",descripcion="Lobos humanos",imagen=R.drawable.lobo)
        //repositorio.elimarNovela(Tarjeta(id = 2, nombre = "", descripcion = "", imagen = 0))


        listaTarjetas = repositorio.obtenerTodasLasNovelas()

        //3 inicializamos el adapter-
        adapter = TarjetaAdapter(listaTarjetas)
        recyclerView.adapter = adapter


    }//------------------------------------------------------






        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activityMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}