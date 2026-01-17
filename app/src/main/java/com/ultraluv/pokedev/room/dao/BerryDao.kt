package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Berry

@Dao
interface BerryDao {
    @Query("SELECT * FROM berry")
    suspend fun getAll(): List<Berry>

    @Query("SELECT * FROM berry WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): Berry?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg berry: Berry)

    @Delete
    suspend fun delete(berry: Berry)
}