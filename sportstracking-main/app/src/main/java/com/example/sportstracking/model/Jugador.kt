package com.example.sportstracking.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.sportstracking.core.Constants.Companion.PLAYER_TABLE
import java.util.Date

@Entity(tableName = PLAYER_TABLE)
data class Jugador (
    @PrimaryKey(autoGenerate = true)
    var jugadorId: Int = 0,
    @ColumnInfo
    var nombre: String,
    @ColumnInfo
    var apellido: String,
    @ColumnInfo
    var fechaNacimiento: Date
)