package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Version

@Dao
interface VersionDao {
    @Query("SELECT * FROM version")
    suspend fun getAll(): List<Version>

    @Query("SELECT * FROM version WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): Version?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg version: Version)

    @Delete
    suspend fun delete(version: Version)
}