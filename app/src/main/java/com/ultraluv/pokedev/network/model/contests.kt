package com.ultraluv.pokedev.network.model

import kotlinx.serialization.Serializable

/**
 * Contest types are categories judges used to weigh a Pokémon's condition in Pokémon contests. See:
 * https://pokeapi.co/docs/v2#contest-types
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param berryFlavor The berry flavor that correlates with this contest type.
 * @param names The name of this resource listed in different languages and colors.
 */
@Serializable
public data class ContestType(
  override val id: Int? = null,
  override val name: String? = null,
  val berryFlavor: NamedAPIResource? = null, // BerryFlavor
  val names: List<ContestName>? = emptyList(),
) : NamedModel

/**
 * The name of a contest type listed in different languages and colors. See:
 * https://pokeapi.co/docs/v2#contestname
 *
 * @param name The name for this contest type in this language.
 * @param color A detail color value that is used for this contest type in various game UIs.
 * @param language The language that this name is in.
 */
@Serializable
public data class ContestName(
  val name: String? = null,
  val color: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * Contest effects refer to the effects of moves when used in contests. See:
 * https://pokeapi.co/docs/v2#contest-effects
 *
 * @param id The identifier for this resource.
 * @param appeal The base number of hearts the user of this move gets.
 * @param jam The base number of hearts the user's opponent loses.
 * @param effectEntries The result of this contest effect listed in different languages.
 * @param flavorTextEntries The flavor text of this contest effect listed in different languages.
 */
@Serializable
public data class ContestEffect(
  override val id: Int? = null,
  val appeal: Int? = null,
  val jam: Int? = null,
  val effectEntries: List<Effect>? = emptyList(),
  val flavorTextEntries: List<FlavorText>? = emptyList(),
) : Model

/**
 * Super contest effects refer to the effects of moves when used in super contests. See:
 * https://pokeapi.co/docs/v2#super-contest-effects
 *
 * @param id The identifier for this resource.
 * @param appeal The level of appeal this super contest effect has.
 * @param flavorTextEntries The flavor text of this super contest effect listed in different
 *   languages.
 * @param moves A list of moves that have this super contest effect.
 */
@Serializable
public data class SuperContestEffect(
  override val id: Int? = null,
  val appeal: Int? = null,
  val flavorTextEntries: List<FlavorText>? = emptyList(),
  val moves: List<NamedAPIResource>? = emptyList(), // Move
) : Model
