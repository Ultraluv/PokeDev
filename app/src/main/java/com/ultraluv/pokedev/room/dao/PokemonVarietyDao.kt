package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.PokemonVariety

@Dao
interface PokemonVarietyDao {
    @Query("SELECT * FROM pokemonVariety")
    suspend fun getAll(): List<PokemonVariety>

    @Query("SELECT * FROM pokemonVariety WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): PokemonVariety?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg pokemonVariety: PokemonVariety)

    @Delete
    suspend fun delete(pokemonVariety: PokemonVariety)
}