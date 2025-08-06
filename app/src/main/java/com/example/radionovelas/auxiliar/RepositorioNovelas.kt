package com.example.radionovelas.auxiliar

import android.content.Context
import android.widget.Toast
import com.example.radionovelas.basedatos.AppDatabase
import com.example.radionovelas.tarjeta.Tarjeta
import com.example.radionovelas.basedatos.novelaDao
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

//clase repositorio para solo instanciarla desde el activity

// usa lauch cuando no debuelve nada corutina
//suspend fun cuando devuelve algo

class RepositorioNovelas(context : Context) {

    private val db = AppDatabase.obtenemosInstancia(context) //obtenemos la instancia de la base de datos
    private val dao=db.novelaDao() //obtenemos el dao de la base de datos}


    fun insertarNovela(nombre : String, descripcion : String, imagen : Int){
        //creamos una nueva tarjeta
        val nuevaNovela = Tarjeta(nombre = nombre, descripcion = descripcion, imagen = imagen)
        //insertamos la nueva tarjeta en la base de datos
        CoroutineScope(Dispatchers.IO).launch{
            dao.insert(nuevaNovela)
        }
    }

    //eliminar una novela de la base de datos
    fun  elimarNovela(novela: Tarjeta){
        CoroutineScope(Dispatchers.IO).launch {
            dao.delete(novela)

        }
    }

    //eliminar un rango de novelas
    fun eliminarRangoNovelas(rangoInicio: Int, rangoFinal: Int) {
        CoroutineScope(Dispatchers.IO).launch {
            dao.eliminarRangoNovelas(rangoInicio, rangoFinal)
        }
    }

    //obtener todas las novelas de la base de datos
    suspend fun obtenerTodasLasNovelas() : List<Tarjeta> {

        return dao.obtenerTodosLasNovelas()// ya esta ejecutando una corrutina
    }
}


