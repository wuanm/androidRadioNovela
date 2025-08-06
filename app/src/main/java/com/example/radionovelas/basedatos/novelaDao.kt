package com.example.radionovelas.basedatos
import com.example.radionovelas.tarjeta.Tarjeta
import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query


@Dao
interface novelaDao {

@Insert(onConflict = OnConflictStrategy.IGNORE)
suspend fun insert(novela: Tarjeta)

@Delete
suspend fun delete(novela: Tarjeta)

@Query("SELECT * FROM tarjetas ORDER BY nombre ASC")
suspend fun obtenerTodosLasNovelas() : List<Tarjeta>


@Query("DELETE FROM tarjetas WHERE id BETWEEN :inicio AND :fin")
suspend fun eliminarRangoNovelas(inicio: Int, fin: Int)


}