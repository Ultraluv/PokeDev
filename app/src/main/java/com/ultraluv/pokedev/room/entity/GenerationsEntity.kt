package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "generations")
data class Generations(
    @ColumnInfo(name = "name") val name: String? = null,
    @PrimaryKey @ColumnInfo(name = "url") val url: String,
)