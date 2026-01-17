package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.PokemonSpecies

@Dao
interface PokemonSpeciesDao {
    @Query("SELECT * FROM pokemonSpecies")
    suspend fun getAll(): List<PokemonSpecies>

    @Query("SELECT * FROM pokemonSpecies WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): PokemonSpecies?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg pokemonSpecies: PokemonSpecies)

    @Delete
    suspend fun delete(pokemonSpecies: PokemonSpecies)
}