package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "item")
data class Item(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "cost") val cost: Int? = null,
    @ColumnInfo(name = "flingPower") val flingPower: Int? = null,
    // Todo Converters
    @ColumnInfo(name = "flingEffect") val flingEffect: NamedAPIResource? = null, // ItemFlingEffect
    // Todo Converters
    @ColumnInfo(name = "attributes") val attributes: List<NamedAPIResource>? = emptyList(), // ItemAttribute
    // Todo Converters
    @ColumnInfo(name = "category") val category: NamedAPIResource? = null, // ItemCategory
    // Todo Converters
    @ColumnInfo(name = "effectEntries") val effectEntries: List<VerboseEffect>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "flavorTextEntries") val flavorTextEntries: List<VersionGroupFlavorText>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "gameIndices") val gameIndices: List<GenerationGameIndex>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "names") val names: List<Name>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "heldByPokemon") val heldByPokemon: List<ItemHolderPokemon>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "babyTriggerFor") val babyTriggerFor: APIResource? = null, // EvolutionChain
    // Todo Converters
    @ColumnInfo(name = "sprites") val sprites: ItemSprites? = null,
    // Todo Converters
    @ColumnInfo(name = "machines") val machines: List<MachineVersionDetail>? = emptyList(),
)

data class VerboseEffect(
    val effect: String? = null,
    val shortEffect: String? = null,
    val language: NamedAPIResource? = null, // Language
)

data class VersionGroupFlavorText(
    val text: String? = null,
    val language: NamedAPIResource? = null, // Language
    val versionGroup: NamedAPIResource? = null, // VersionGroup
)

data class GenerationGameIndex(
    val gameIndex: Int? = null,
    val generation: NamedAPIResource? = null, // Generation
)

data class ItemHolderPokemon(
    val pokemon: NamedAPIResource? = null, // PokemonVariety
    val versionDetails: List<ItemHolderPokemonVersionDetail>? = emptyList(),
)

public data class ItemHolderPokemonVersionDetail(
    val rarity: Int? = null,
    val version: NamedAPIResource? = null, // Version
)

data class ItemSprites(
    val default: String? = null,
)

data class MachineVersionDetail(
    val machine: APIResource? = null, //Machine
    val versionGroup: NamedAPIResource? = null, // VersionGroup
)