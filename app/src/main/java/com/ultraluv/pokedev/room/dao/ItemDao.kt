package com.ultraluv.pokedev.room.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.ultraluv.pokedev.room.entity.Item

@Dao
interface ItemDao {
    @Query("SELECT * FROM item")
    suspend fun getAll(): List<Item>

    @Query("SELECT * FROM item WHERE id = :idOrName OR name = :idOrName LIMIT 1")
    suspend fun findByName(idOrName: String): Item?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(vararg item: Item)

    @Delete
    suspend fun delete(item: Item)
}