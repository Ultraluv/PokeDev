package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Move

@Dao
interface MoveDao {
    @Query("SELECT * FROM move")
    suspend fun getAll(): List<Move>

    @Query("SELECT * FROM move WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): Move?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg move: Move)

    @Delete
    suspend fun delete(move: Move)
}