package com.example.radionovelas.basedatos

import android.content.Context
import androidx.room.RoomDatabase
import com.example.radionovelas.tarjeta.Tarjeta
import androidx.room.Database
import androidx.room.Room

@Database(entities = [Tarjeta :: class,Capitulos:: class],version = 20)
abstract class AppDatabase : RoomDatabase(){

//obtenemos el dao de la base de datos
abstract fun novelaDao() : novelaDao
abstract fun capituloDao() : CapituloDao


//creamos la intancia de la base de datos
companion object {
    @Volatile
    private var instancia : AppDatabase? = null

    fun obtenemosInstancia(context : Context): AppDatabase{
        return instancia ?: synchronized(this){
            val instanciaNueva= Room.databaseBuilder(
                context.applicationContext, //contexto de la aplicacion
                AppDatabase::class.java, //clase de la base de datos
                "novela_db" //nombre de la base de datos"
            )
            //para eliminar datos si se actualiza la version
                .fallbackToDestructiveMigration()
                .build()
            instancia = instanciaNueva //guardamos la instancia
            instanciaNueva //retornamos la instancia
        }
    }
}

}