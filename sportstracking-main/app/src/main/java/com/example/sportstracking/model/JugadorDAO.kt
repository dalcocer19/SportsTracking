package com.example.sportstracking.model

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface JugadorDAO {

    @Query("SELECT * from table_player ORDER BY jugadorId ASC")
    fun getAllPlayers(): Flow<List<Jugador>>
    @Query("SELECT * FROM table_player WHERE jugadorId = :id")
    fun getPlayer(id: Int): Jugador
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    fun insertPlayer(jugador: Jugador)
    @Delete
    fun deletePlayer(jugador: Jugador)
}