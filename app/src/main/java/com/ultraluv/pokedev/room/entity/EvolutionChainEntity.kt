package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "evolutionChain")
data class EvolutionChain(
    @PrimaryKey val id: Int? = null,
    // Todo Converters
    @ColumnInfo(name = "babyTriggerItem") val babyTriggerItem: NamedAPIResource? = null, // Item
    // Todo Converters
    @ColumnInfo(name = "chain") val chain: ChainLink? = null,
)

data class ChainLink(
    val isBaby: Boolean = false,
    val species: NamedAPIResource? = null, // PokemonSpecies
    val evolutionDetails: List<EvolutionDetail>? = emptyList(),
    val evolvesTo: List<ChainLink>? = emptyList(),
)

data class EvolutionDetail(
    val trigger: NamedAPIResource? = null, // EvolutionTrigger
    val item: NamedAPIResource? = null, // Item
    val gender: Int? = null,
    val heldItem: NamedAPIResource? = null, // Item
    val knownMove: NamedAPIResource? = null, // Move
    val knownMoveType: NamedAPIResource? = null, // Type
    val location: NamedAPIResource? = null, // Location
    val minLevel: Int? = null,
    val minHappiness: Int? = null,
    val minBeauty: Int? = null,
    val minAffection: Int? = null,
    val partySpecies: NamedAPIResource? = null, // PokemonSpecies
    val partyType: NamedAPIResource? = null, // Type
    val relativePhysicalStats: Int? = null,
    val timeOfDay: String? = null,
    val tradeSpecies: NamedAPIResource? = null, //PokemonSpecies
    val needsOverworldRain: Boolean = false,
    val turnUpsideDown: Boolean = false,
)