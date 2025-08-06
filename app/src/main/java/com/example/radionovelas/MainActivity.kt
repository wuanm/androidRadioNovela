package com.example.radionovelas

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.FrameLayout
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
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
import com.example.radionovelas.basedatos.CapituloDao
import com.example.radionovelas.basedatos.CapituloSeeder
import com.example.radionovelas.basedatos.novelaDao
import com.google.firebase.crashlytics.buildtools.reloc.org.apache.commons.logging.Log
import kotlinx.coroutines.launch

//importamos el  retroceso
import com.example.radionovelas.auxiliar.BackPressHandler
class MainActivity : AppCompatActivity() {

    private var capitulosseeder : CapituloSeeder? = null

    //recicler
    private lateinit var recyclerView : RecyclerView
    private lateinit var adapter : TarjetaAdapter
    private lateinit var listaTarjetas : List<Tarjeta>
    private lateinit var textViewCapitulos : TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)



        //mostrar el imagen de kaliman
        Handler(Looper.getMainLooper()).postDelayed({
            val mainKaliman = findViewById<LinearLayout>(R.id.activityMainKaliman)

            val mainContent = findViewById<LinearLayout>(R.id.activityMain)

            //ocultar la imagen
            mainKaliman.visibility = View.GONE

            //mostrar el contenido
            mainContent.visibility = View.VISIBLE
        },3000)//esperar 2 segundos

        //configuramos el boton de retroceso celular
        BackPressHandler(this).enable()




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
        //repositorio.elimarNovela(Tarjeta(id >2, nombre = "", descripcion = "", imagen = 0))
       // repositorio.eliminarRangoNovelas(1,23)
        //repositorio.insertarNovela(nombre="Kaliman",descripcion="Valle de los vampiros",imagen=R.drawable.vallevampiros)





        listaTarjetas = repositorio.obtenerTodasLasNovelas()



        // Creamos el adapter y le pasamos la lista y una función que se llama cuando se hace clic en una tarjeta
        adapter = TarjetaAdapter(listaTarjetas) { tarjetaSeleccionada ->
            // Llamamos a una función que mostrará el fragmento con los capítulos de esa novela
            mostrarFragmentoCapitulos(tarjetaSeleccionada.id)
        }
        recyclerView.adapter = adapter  // Asignamos el adapter al RecyclerView

    }//------------------------------------------------------

//insertamos las capitulos de kaliman
  val db = AppDatabase.obtenemosInstancia(this)
        val capituloDao = db.capituloDao()

        val capitulosSeeder = CapituloSeeder(capituloDao)
        lifecycleScope.launch {
            val existentes = capituloDao.mostrarCapitulosPorNovela(1)
            if (existentes.isEmpty()) {
                capitulosSeeder.insertarCapitulosKaliman(novelaId = 1)
            }
        }



        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.activityMain)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    // Esta función muestra el fragmento de capítulos y oculta la pantalla principal
    private fun mostrarFragmentoCapitulos(novelaId: Int) {
        // Obtenemos los contenedores del layout
        val mainContent = findViewById<LinearLayout>(R.id.activityMain)
        val fragmentContainer = findViewById<FrameLayout>(R.id.fragmentContainer)


        // Ocultamos el contenido principal y mostramos el contenedor del fragmento
        mainContent.visibility = View.GONE
        fragmentContainer.visibility = View.VISIBLE

        // Creamos el fragmento y le pasamos el ID de la novela seleccionada
        val fragment = FragmentCapitulos.newInstance(novelaId)

        // Reemplazamos el contenedor con el fragmento
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment) // Importante: usar el ID del FrameLayout
            .addToBackStack(null) // Permite volver atrás con el botón de retroceso
            .commit()
    }

}