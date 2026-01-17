package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Generations

@Dao
interface GenerationsDao {
    @Query("SELECT * FROM generations")
    suspend fun getAll(): List<Generations>

    @Query("SELECT * FROM generations WHERE url = :url LIMIT 1")
    suspend fun findByUrl(url: String): Generations?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg generations: Generations)

    @Delete
    suspend fun delete(generations: Generations)
}