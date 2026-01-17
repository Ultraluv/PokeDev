package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Generation

@Dao
interface GenerationDao {
    @Query("SELECT * FROM generation")
    suspend fun getAll(): List<Generation>

    @Query("SELECT * FROM generation WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): Generation?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg generation: Generation)

    @Delete
    suspend fun delete(generation: Generation)
}