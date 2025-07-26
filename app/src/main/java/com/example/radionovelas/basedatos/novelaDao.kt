package com.example.radionovelas.basedatos
import com.example.radionovelas.tarjeta.Tarjeta
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query

@Dao
interface novelaDao {

@Insert
suspend fun insert(novela: Tarjeta)

@Delete
suspend fun delete(novela: Tarjeta)

@Query("SELECT * FROM tarjetas")
suspend fun obtenerTodosLasNovelas() : List<Tarjeta>
}