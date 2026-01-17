package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.VersionGroup

@Dao
interface VersionGroupDao {
    @Query("SELECT * FROM versionGroup")
    suspend fun getAll(): List<VersionGroup>

    @Query("SELECT * FROM versionGroup WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): VersionGroup?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg versionGroup: VersionGroup)

    @Delete
    suspend fun delete(versionGroup: VersionGroup)
}