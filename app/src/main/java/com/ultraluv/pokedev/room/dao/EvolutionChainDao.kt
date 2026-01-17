package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.EvolutionChain

@Dao
interface EvolutionChainDao {
    @Query("SELECT * FROM evolutionChain")
    suspend fun getAll(): List<EvolutionChain>

    @Query("SELECT * FROM evolutionChain WHERE id = :id LIMIT 1")
    suspend fun findByName(id: String): EvolutionChain?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg evolutionChain: EvolutionChain)

    @Delete
    suspend fun delete(evolutionChain: EvolutionChain)
}