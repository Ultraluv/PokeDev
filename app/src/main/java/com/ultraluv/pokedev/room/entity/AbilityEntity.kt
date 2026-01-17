package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "ability")
data class Ability(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "isMainSeries") val isMainSeries: Boolean = false,
    // Todo Converters
    @ColumnInfo(name = "generation") val generation: NamedAPIResource? = null, // Generation
    // Todo Converters
    @ColumnInfo(name = "names") val names: List<Name>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "effectEntries") val effectEntries: List<VerboseEffect>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "effectChanges") val effectChanges: List<AbilityEffectChange>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "flavorTextEntries") val flavorTextEntries: List<AbilityFlavorText>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "pokemon") val pokemon: List<AbilityPokemon>? = emptyList(),
)

data class AbilityFlavorText(
    val flavorText: String? = null,
    val language: NamedAPIResource? = null, // Language
    val versionGroup: NamedAPIResource? = null, // VersionGroup
)

data class AbilityPokemon(
    val isHidden: Boolean = false,
    val slot: Int? = null,
    val pokemon: NamedAPIResource? = null, // PokemonVariety
)