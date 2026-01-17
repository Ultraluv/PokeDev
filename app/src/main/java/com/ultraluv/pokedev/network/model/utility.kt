package com.ultraluv.pokedev.network.model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

/**
 * Languages are resources for translating API resource information into different languages. They
 * have an identifier and several codes for different language standards. See:
 * https://pokeapi.co/docs/v2#languages
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param official Whether or not the language is official.
 * @param iso639 The two-letter code of the language as per ISO 639.
 * @param iso3166 The two-letter code of the country as per ISO 3166.
 * @param names The localized names for this language resource.
 */
@Serializable
public data class Language(
  override val id: Int? = null,
  override val name: String? = null,
  val official: Boolean? = null,
  val iso639: String? = null,
  val iso3166: String? = null,
  val names: List<Name>? = emptyList(),
) : NamedModel

/**
 * The localized description for an API resource in a specific language. See:
 * https://pokeapi.co/docs/v2#description
 *
 * @param description The localized description for an API resource in a specific language.
 * @param language The language this description is in.
 */
@Serializable
public data class Description(
  val description: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * The localized effect text for an API resource in a specific language. See:
 * https://pokeapi.co/docs/v2#effect
 *
 * @param effect The localized effect text.
 * @param language The language this effect is in.
 */
@Serializable
public data class Effect(
  val effect: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * Encounter details for a Pokémon in a specific location area. See:
 * https://pokeapi.co/docs/v2#encounter
 *
 * @param minLevel The lowest level the Pokémon could be encountered at.
 * @param maxLevel The highest level the Pokémon could be encountered at.
 * @param conditionValues A list of condition values affecting this encounter.
 * @param chance The chance of the encounter.
 * @param method The method by which the encounter happens.
 */
@Serializable
public data class Encounter(
  val minLevel: Int? = null,
  val maxLevel: Int? = null,
  val conditionValues: List<NamedAPIResource>? = emptyList(), // EncounterConditionValue
  val chance: Int? = null,
  val method: NamedAPIResource? = null, // EncounterMethod
)

/**
 * The localized flavor text for an API resource in a specific language. See:
 * https://pokeapi.co/docs/v2#flavortext
 *
 * @param flavorText The localized flavor text.
 * @param language The language this flavor text is in.
 */
@Serializable
public data class FlavorText(
  val flavorText: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * Generation game index for a resource. See: https://pokeapi.co/docs/v2#generationgameindex
 *
 * @param gameIndex The internal id of an API resource within game data.
 * @param generation The generation relevant to this game index.
 */
@Serializable
public data class GenerationGameIndex(
  val gameIndex: Int? = null,
  val generation: NamedAPIResource? = null, // Generation
)

/**
 * Machine and version group details. See: https://pokeapi.co/docs/v2#machineversiondetail
 *
 * @param machine The machine that teaches a move from an item.
 * @param versionGroup The version group relevant to this machine.
 */
@Serializable
public data class MachineVersionDetail(
  val machine: APIResource? = null, //Machine
  val versionGroup: NamedAPIResource? = null, // VersionGroup
)

/**
 * The localized name for an API resource in a specific language. See:
 * https://pokeapi.co/docs/v2#name
 *
 * @param name The localized name for an API resource in a specific language.
 * @param language The language this name is in.
 */
@Serializable
public data class Name(
  val name: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * The verbose effect text for an API resource in a specific language. See:
 * https://pokeapi.co/docs/v2#verboseeffect
 *
 * @param effect The localized effect text.
 *        本地化的效果描述文本。
 * @param shortEffect The localized effect text in brief.
 *        本地化的简要效果描述。
 * @param language The language this effect is in.
 *        该效果文本所使用的语言。
 */
@Serializable
public data class VerboseEffect(
  val effect: String? = null,
  val shortEffect: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * Version encounter details for a Pokémon in a specific version. See:
 * https://pokeapi.co/docs/v2#versionencounterdetail
 *
 * @param version The version relevant to this encounter detail.
 * @param maxChance The total chance of all encounter details.
 * @param encounterDetails A list of encounters and their specifics.
 */
@Serializable
public data class VersionEncounterDetail(
  val version: NamedAPIResource? = null, // Version
  val maxChance: Int? = null,
  val encounterDetails: List<Encounter>? = emptyList(),
)

/**
 * Game index for a resource in a specific version. See: https://pokeapi.co/docs/v2#versiongameindex
 *
 * @param gameIndex The internal id of an API resource within game data.
 * @param version The version relevant to this game index.
 */
@Serializable
public data class VersionGameIndex(
  @SerializedName("game_index")
  val gameIndex: Int? = null,
  val version: NamedAPIResource? = null, // Version
)

/**
 * The localized flavor text for a version group. See:
 * https://pokeapi.co/docs/v2#versiongroupflavortext
 *
 * @param text The localized flavor text for a version group.
 * @param language The language this flavor text is in.
 * @param versionGroup The version group which uses this flavor text.
 */
@Serializable
public data class VersionGroupFlavorText(
  val text: String? = null,
  val language: NamedAPIResource? = null, // Language
  val versionGroup: NamedAPIResource? = null, // VersionGroup
)
