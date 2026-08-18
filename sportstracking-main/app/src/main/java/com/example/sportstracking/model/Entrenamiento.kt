package com.example.sportstracking.model

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.sportstracking.core.Constants.Companion.TRAINING_TABLE
import java.util.*

@Entity(tableName = TRAINING_TABLE)
data class Entrenamiento(
    @PrimaryKey(autoGenerate = true)
    var entrenamientoId : Int = 0,
    @ColumnInfo
    var fecha : Date,
    @ColumnInfo
    var descripcion : String
)