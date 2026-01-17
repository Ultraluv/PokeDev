package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "generation")
data class Generation(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "abilities") val abilities: List<NamedAPIResource>? = emptyList(), // Ability
    @ColumnInfo(name = "names") val names: List<Name>? = emptyList(),
    @ColumnInfo(name = "mainRegion") val mainRegion: NamedAPIResource? = null, // Region
    @ColumnInfo(name = "moves") val moves: List<NamedAPIResource>? = emptyList(), // Move
    @ColumnInfo(name = "pokemonSpecies") val pokemonSpecies: List<NamedAPIResource>? = emptyList(), //PokemonSpecies
    @ColumnInfo(name = "types") val types: List<NamedAPIResource>? = emptyList(), // Type
    @ColumnInfo(name = "versionGroups") val versionGroups: List<NamedAPIResource>? = emptyList(), // VersionGroup
)