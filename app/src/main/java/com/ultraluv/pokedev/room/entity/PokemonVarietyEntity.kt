package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemonVariety")
data class PokemonVariety(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "baseExperience") val baseExperience: Int? = null,
    @ColumnInfo(name = "height") val height: Int? = null,
    @ColumnInfo(name = "isDefault") val isDefault: Boolean = false,
    @ColumnInfo(name = "order") val order: Int? = null,
    @ColumnInfo(name = "weight") val weight: Int? = null,
    // Todo Converters
    @ColumnInfo(name = "species") val species: NamedAPIResource? = null, // PokemonSpecies
    // Todo Converters
    @ColumnInfo(name = "abilities") val abilities: List<PokemonAbility>? = null,
    // Todo Converters
    @ColumnInfo(name = "forms") val forms: List<NamedAPIResource>? = emptyList(), // PokemonForm
    // Todo Converters
    @ColumnInfo(name = "gameIndices") val gameIndices: List<VersionGameIndex>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "heldItems") val heldItems: List<PokemonHeldItem>? = emptyList(),
    @ColumnInfo(name = "locationAreaEncounters") val locationAreaEncounters: String? = null,
    // Todo Converters
    @ColumnInfo(name = "moves") val moves: List<PokemonMove>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "stats") val stats: List<PokemonStat>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "types") val types: List<PokemonType>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "pastTypes") val pastTypes: List<PokemonPastType>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "pastAbilities") val pastAbilities: List<PokemonPastAbility>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "cries") val cries: PokemonCries? = null,
    // Todo Converters
    @ColumnInfo(name = "sprites") val sprites: PokemonSprites? = null,
)

data class VersionGameSprites(
    val generationI: GenerationIGameSprites? = null,
    val generationIi: GenerationIiGameSprites? = null,
    val generationIii: GenerationIiiGameSprites? = null,
    val generationIv: GenerationIvGameSprites? = null,
    val generationV: GenerationVGameSprites? = null,
    val generationVi: GenerationViGameSprites? = null,
    val generationVii: GenerationViiGameSprites? = null,
    val generationViii: GenerationViiiGameSprites? = null,
)

data class GenerationIGameSprites(
    val redBlue: GameSprites? = null,
    val yellow: GameSprites? = null,
)

data class GenerationIiGameSprites(
    val crystal: GameSprites? = null,
    val gold: GameSprites? = null,
    val silver: GameSprites? = null,
)

data class GenerationIiiGameSprites(
    val emerald: GameSprites? = null,
    val fireredLeafgreen: GameSprites? = null,
    val rubySapphire: GameSprites? = null,
)

data class GenerationIvGameSprites(
    val diamondPearl: GameSprites? = null,
    val heartgoldSoulsilver: GameSprites? = null,
    val platinum: GameSprites? = null,
)

data class GenerationVGameSprites(
    val blackWhite: BlackWhiteSprites? = null,
)

data class BlackWhiteSprites(
    val animated: GameSprites? = null,
    val backDefault: String? = null,
    val backFemale: String? = null,
    val backShiny: String? = null,
    val backShinyFemale: String? = null,
    val frontDefault: String? = null,
    val frontFemale: String? = null,
    val frontShiny: String? = null,
    val frontShinyFemale: String? = null,
)

data class GenerationViGameSprites(
    val omegaRubyAlphaSapphire: GameSprites? = null,
    val xY: GameSprites? = null,
)

data class GenerationViiGameSprites(
    val icons: GameSprites? = null,
    val ultraSunUltraMoon: GameSprites? = null,
)

data class GenerationViiiGameSprites(
    val icons: GameSprites? = null,
)

data class VersionGameIndex(
    val gameIndex: Int? = null,
    val version: NamedAPIResource? = null, // Version
)

data class PokemonType(
    val slot: Int? = null,
    val type: NamedAPIResource? = null, // Type
)

data class PokemonStat(
    val stat: NamedAPIResource? = null, // Stat
    val effort: Int? = null,
    val baseStat: Int? = null,
)

data class PokemonSprites(
    val backDefault: String? = null,
    val backShiny: String? = null,
    val frontDefault: String? = null,
    val frontShiny: String? = null,
    val backFemale: String? = null,
    val backShinyFemale: String? = null,
    val frontFemale: String? = null,
    val frontShinyFemale: String? = null,
    val other: OtherGameSprites? = null,
    val versions: VersionGameSprites? = null,
)

data class PokemonPastType(
    val generation: NamedAPIResource? = null, // Generation
    val types: List<PokemonType>? = emptyList(),
)

data class PokemonPastAbility(
    val generation: NamedAPIResource? = null, // Generation
    val abilities: List<PokemonAbility>? = emptyList(),
)

data class PokemonMoveVersion(
    val moveLearnMethod: NamedAPIResource? = null, // MoveLearnMethod
    val versionGroup: NamedAPIResource? = null, // VersionGroup
    val levelLearnedAt: Int? = null,
    val order: Int? = null,
)

data class PokemonMove(
    val move: NamedAPIResource? = null, // Move
    val versionGroupDetails: List<PokemonMoveVersion>? = emptyList(),
)

data class PokemonHeldItemVersion(
    val version: NamedAPIResource? = null, // Version
    val rarity: Int? = null,
)

data class PokemonHeldItem(
    val item: NamedAPIResource? = null, // Item
    val versionDetails: List<PokemonHeldItemVersion>? = emptyList(),
)

data class PokemonCries(
    val latest: String? = null,
    val legacy: String? = null,
)

data class PokemonAbility(
    val isHidden: Boolean = false,
    val slot: Int? = null,
    val ability: NamedAPIResource? = null, // Ability
)

data class OtherGameSprites(
    val dreamWorld: GameSprites? = null,
    val home: GameSprites? = null,
    val officialArtwork: GameSprites? = null,
    val showdown: GameSprites? = null,
)

data class NamedAPIResource(
    val name: String? = null,
    val url: String? = null,
)

data class GameSprites(
    val animated: GameSprites? = null,
    val backDefault: String? = null,
    val backGray: String? = null,
    val backTransparent: String? = null,
    val backFemale: String? = null,
    val backShiny: String? = null,
    val backShinyTransparent: String? = null,
    val backShinyFemale: String? = null,
    val frontDefault: String? = null,
    val frontGray: String? = null,
    val frontTransparent: String? = null,
    val frontFemale: String? = null,
    val frontShiny: String? = null,
    val frontShinyTransparent: String? = null,
    val frontShinyFemale: String? = null,
)