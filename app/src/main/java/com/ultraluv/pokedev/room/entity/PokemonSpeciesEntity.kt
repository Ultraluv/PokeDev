package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemonSpecies")
data class PokemonSpecies(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "order") val order: Int? = null,
    @ColumnInfo(name = "genderRate") val genderRate: Int? = null,
    @ColumnInfo(name = "captureRate") val captureRate: Int? = null,
    @ColumnInfo(name = "baseHappiness") val baseHappiness: Int? = null,
    @ColumnInfo(name = "isBaby") val isBaby: Boolean = false,
    @ColumnInfo(name = "isLegendary") val isLegendary: Boolean = false,
    @ColumnInfo(name = "isMythical") val isMythical: Boolean = false,
    @ColumnInfo(name = "hatchCounter") val hatchCounter: Int? = null,
    @ColumnInfo(name = "hasGenderDifferences") val hasGenderDifferences: Boolean = false,
    @ColumnInfo(name = "formsSwitchable") val formsSwitchable: Boolean = false,
    // Todo Converters
    @ColumnInfo(name = "growthRate") val growthRate: NamedAPIResource? = null, // GrowthRate
    // Todo Converters
    @ColumnInfo(name = "pokedexNumbers") val pokedexNumbers: List<PokemonSpeciesDexEntry>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "eggGroups") val eggGroups: List<NamedAPIResource>? = emptyList(), // EggGroup
    // Todo Converters
    @ColumnInfo(name = "color") val color: NamedAPIResource? = null, // PokemonColor
    // Todo Converters
    @ColumnInfo(name = "shape") val shape: NamedAPIResource? = null, // PokemonShape
    // Todo Converters
    @ColumnInfo(name = "evolvesFromSpecies") val evolvesFromSpecies: NamedAPIResource? = null, // PokemonSpecies
    // Todo Converters
    @ColumnInfo(name = "evolutionChain") val evolutionChain: APIResource? = null, // EvolutionChain
    // Todo Converters
    @ColumnInfo(name = "habitat") val habitat: NamedAPIResource? = null, // PokemonHabitat
    // Todo Converters
    @ColumnInfo(name = "generation") val generation: NamedAPIResource? = null, // Generation
    // Todo Converters
    @ColumnInfo(name = "names") val names: List<Name>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "palParkEncounters") val palParkEncounters: List<PalParkEncounterArea>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "formDescriptions") val formDescriptions: List<Description>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "genera") val genera: List<Genus>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "varieties") val varieties: List<PokemonSpeciesVariety>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "flavorTextEntries") val flavorTextEntries: List<PokemonSpeciesFlavorText>? = emptyList(),
)

data class PokemonSpeciesDexEntry(
    val entryNumber: Int? = null,
    val pokedex: NamedAPIResource? = null, // Pokedex
)

data class APIResource(
    val url: String? = null,
)

data class Name(
    val name: String? = null,
    val language: NamedAPIResource? = null, // Language
)

data class PalParkEncounterArea(
    val baseScore: Int? = null,
    val rate: Int? = null,
    val area: NamedAPIResource? = null, // PalParkArea
)

data class Description(
    val description: String? = null,
    val language: NamedAPIResource? = null, // Language
)

data class Genus(
    val genus: String? = null,
    val language: NamedAPIResource? = null, // Language
)

data class PokemonSpeciesVariety(
    val isDefault: Boolean = false,
    val variety: NamedAPIResource? = null, // PokemonVariety
)

data class PokemonSpeciesFlavorText(
    val flavorText: String? = null,
    val language: NamedAPIResource? = null, // Language
    val version: NamedAPIResource? = null, // Version
)