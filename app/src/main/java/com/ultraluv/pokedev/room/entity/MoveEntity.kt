package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "move")
data class Move(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "accuracy") val accuracy: Int? = null,
    @ColumnInfo(name = "effectChance") val effectChance: Int? = null,
    @ColumnInfo(name = "pp") val pp: Int? = null,
    @ColumnInfo(name = "priority") val priority: Int? = null,
    @ColumnInfo(name = "power") val power: Int? = null,
    // Todo Converters
    @ColumnInfo(name = "contestCombos") val contestCombos: ContestComboSets? = null,
    // Todo Converters
    @ColumnInfo(name = "contestType") val contestType: NamedAPIResource? = null, // ContestType
    // Todo Converters
    @ColumnInfo(name = "contestEffect") val contestEffect: APIResource? = null, // ContestEffect
    // Todo Converters
    @ColumnInfo(name = "superContestEffect") val superContestEffect: APIResource? = null, // SuperContestEffect
    // Todo Converters
    @ColumnInfo(name = "damageClass") val damageClass: NamedAPIResource? = null, // MoveDamageClass
    // Todo Converters
    @ColumnInfo(name = "effectEntries") val effectEntries: List<VerboseEffect>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "effectChanges") val effectChanges: List<AbilityEffectChange>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "generation") val generation: NamedAPIResource? = null, // Generation
    // Todo Converters
    @ColumnInfo(name = "learnedByPokemon") val learnedByPokemon: List<NamedAPIResource>? = emptyList(), // PokemonVariety
    // Todo Converters
    @ColumnInfo(name = "meta") val meta: MoveMetaData? = null,
    // Todo Converters
    @ColumnInfo(name = "names") val names: List<Name>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "pastValues") val pastValues: List<PastMoveStatValues>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "statChanges") val statChanges: List<MoveStatChange>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "target") val target: NamedAPIResource? = null, // MoveTarget
    // Todo Converters
    @ColumnInfo(name = "type") val type: NamedAPIResource? = null, // Type
    // Todo Converters
    @ColumnInfo(name = "machines") val machines: List<MachineVersionDetail>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "flavorTextEntries") val flavorTextEntries: List<MoveFlavorText>? = emptyList(),
)

data class ContestComboSets(
    val normalSet: ContestComboDetail? = null,
    val superSet: ContestComboDetail? = null,
)

data class ContestComboDetail(
    val useBefore: List<NamedAPIResource>? = emptyList(), // Move
    val useAfter: List<NamedAPIResource>? = emptyList(), // Move
)

data class AbilityEffectChange(
    val effectEntries: List<Effect>? = emptyList(),
    val versionGroup: NamedAPIResource? = null, // VersionGroup
)

data class Effect(
    val effect: String? = null,
    val language: NamedAPIResource? = null, // Language
)

data class MoveMetaData(
    val ailment: NamedAPIResource? = null, // MoveAilment
    val category: NamedAPIResource? = null, // MoveCategory
    val minHits: Int? = null,
    val maxHits: Int? = null,
    val minTurns: Int? = null,
    val maxTurns: Int? = null,
    val drain: Int? = null,
    val healing: Int? = null,
    val critRate: Int? = null,
    val ailmentChance: Int? = null,
    val flinchChance: Int? = null,
    val statChance: Int? = null,
)

data class PastMoveStatValues(
    val accuracy: Int? = null,
    val effectChance: Int? = null,
    val power: Int? = null,
    val pp: Int? = null,
    val effectEntries: List<VerboseEffect>? = emptyList(),
    val type: NamedAPIResource? = null, // Type
    val versionGroup: NamedAPIResource? = null, // VersionGroup
)

data class MoveStatChange(
    val change: Int? = null,
    val stat: NamedAPIResource? = null, // Stat
)

data class MoveFlavorText(
    val flavorText: String? = null,
    val language: NamedAPIResource? = null, // Language
    val versionGroup: NamedAPIResource? = null, //VersionGroup
)