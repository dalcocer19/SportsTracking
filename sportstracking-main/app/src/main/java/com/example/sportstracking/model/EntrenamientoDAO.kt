package com.example.sportstracking.model

import androidx.room.*
import kotlinx.coroutines.flow.Flow


@Dao
interface EntrenamientoDAO {

    @Query("SELECT * from table_training ORDER BY entrenamientoId ASC")
    fun getAllTraining(): Flow<List<Entrenamiento>>

    @Query("SELECT * FROM table_training WHERE entrenamientoId = :id")
    fun getTraining(id: Int): Entrenamiento

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertTraining(entrenamiento: Entrenamiento)

    @Delete
    fun deleteTraining(entrenamiento: Entrenamiento)

   /* @Transaction
    @Query("SELECT * FROM table_training WHERE entrenamientoId = :entrenamientoId")
    fun getTrainingWithPlayers(entrenamientoId: Int): Flow<TrainingWithPlayers>*/
}