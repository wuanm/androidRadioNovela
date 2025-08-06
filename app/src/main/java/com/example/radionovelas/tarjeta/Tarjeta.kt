package com.example.radionovelas.tarjeta
//importar libreria room
import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ColumnInfo
import androidx.room.Index

@Entity(tableName = "tarjetas",
    indices = [Index(value = ["nombre"], unique = true)])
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