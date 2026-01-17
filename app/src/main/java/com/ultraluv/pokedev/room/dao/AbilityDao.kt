package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Ability

@Dao
interface AbilityDao {
    @Query("SELECT * FROM ability")
    suspend fun getAll(): List<Ability>

    @Query("SELECT * FROM ability WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): Ability?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg ability: Ability)

    @Delete
    suspend fun delete(ability: Ability)
}