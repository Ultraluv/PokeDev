package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "version")
data class Version(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    // Todo Converters
    @ColumnInfo(name = "names") val names: List<Name>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "versionGroup") val versionGroup: NamedAPIResource? = null, //VersionGroup
)