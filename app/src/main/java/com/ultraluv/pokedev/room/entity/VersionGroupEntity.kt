package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "versionGroup")
data class VersionGroup(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "order") val order: Int? = null,
    // Todo Converters
    @ColumnInfo(name = "generation") val generation: NamedAPIResource? = null, // Generation
    // Todo Converters
    @ColumnInfo(name = "moveLearnMethods") val moveLearnMethods: List<NamedAPIResource>? = emptyList(), // MoveLearnMethod
    // Todo Converters
    @ColumnInfo(name = "pokedexes") val pokedexes: List<NamedAPIResource>? = emptyList(), // Pokedex
    // Todo Converters
    @ColumnInfo(name = "regions") val regions: List<NamedAPIResource>? = emptyList(), // Region
    // Todo Converters
    @ColumnInfo(name = "versions") val versions: List<NamedAPIResource>? = emptyList(), // Version
)