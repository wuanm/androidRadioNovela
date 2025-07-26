package com.example.radionovelas.tarjeta
//importar libreria room
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo

@Entity(tableName = "tarjetas")
data class Tarjeta (
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    @ColumnInfo(name ="nombre")
    val nombre: String,
    @ColumnInfo(name = "descripcion")
    val descripcion : String,
    @ColumnInfo(name = "imagen")
    val imagen: Int
){
}