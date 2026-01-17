package com.ultraluv.pokedev.network.model

import kotlinx.serialization.Serializable

/**
 * Locations that can be visited within the games. They make up sizable portions of regions, like
 * cities or routes. See: https://pokeapi.co/docs/v2#locations
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param region The region this location can be found in.
 * @param names The name of this resource listed in different languages.
 * @param gameIndices A list of the indices of this location in different games.
 * @param areas A list of areas that can be found in this location.
 */
@Serializable
public data class Location(
  override val id: Int? = null,
  override val name: String? = null,
  val region: NamedAPIResource? = null, // Region
  val names: List<Name>? = emptyList(),
  val gameIndices: List<GenerationGameIndex>? = emptyList(),
  val areas: List<NamedAPIResource>? = emptyList(), // LocationArea
) : NamedModel

/**
 * Location areas are sections of locations, such as floors in a building or cave. Each area has its
 * own set of possible Pokémon encounters. See: https://pokeapi.co/docs/v2#location-areas
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param gameIndex The internal id of an API resource within game data.
 * @param encounterMethodRates A list of methods in which Pokémon may be encountered in this area
 *   and how likely the method is to occur depending on the version of the game.
 * @param location The location this area can be found in.
 * @param names The name of this resource listed in different languages.
 * @param pokemonEncounters A list of Pokémon that can be encountered in this area along with
 *   version specific details about the encounter.
 */
@Serializable
public data class LocationArea(
  override val id: Int? = null,
  override val name: String? = null,
  val gameIndex: Int? = null,
  val encounterMethodRates: List<EncounterMethodRate>? = emptyList(),
  val location: NamedAPIResource? = null, // Location
  val names: List<Name>? = emptyList(),
  val pokemonEncounters: List<PokemonEncounter>? = emptyList(),
) : NamedModel

/**
 * The encounter rate for a specific encounter method in a location area. See:
 * https://pokeapi.co/docs/v2#encountermethodrate
 *
 * @param encounterMethod The method in which Pokémon may be encountered in an area.
 * @param versionDetails The chance of the encounter to occur on a version of the game.
 */
@Serializable
public data class EncounterMethodRate(
  val encounterMethod: NamedAPIResource? = null, // EncounterMethod
  val versionDetails: List<EncounterMethodRateVersionDetail>? = emptyList(),
)

/**
 * The encounter rate for a specific encounter method in a location area and version. See:
 * https://pokeapi.co/docs/v2#encountermethodrateversiondetail
 *
 * @param rate The chance of an encounter to occur.
 * @param version The version of the game in which the encounter can occur with the given chance.
 */
@Serializable
public data class EncounterMethodRateVersionDetail(
  val rate: Int? = null,
  val version: NamedAPIResource? = null, // Version
)

/**
 * A Pokémon encounter in a specific location area. See: https://pokeapi.co/docs/v2#pokemonencounter
 *
 * @param pokemon The Pokémon being encountered.
 * @param versionDetails A list of versions and encounters with Pokémon that might happen in the
 *   referenced location area.
 */
@Serializable
public data class PokemonEncounter(
  val pokemon: NamedAPIResource? = null, // PokemonVariety
  val versionDetails: List<VersionEncounterDetail>? = emptyList(),
)

/**
 * Areas used for grouping Pokémon encounters in Pal Park. They're like habitats that are specific
 * to Pal Park. See: https://pokeapi.co/docs/v2#pal-park-areas
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param names The name of this resource listed in different languages.
 * @param pokemonEncounters A list of Pokémon encountered in this pal park area along with details.
 */
@Serializable
public data class PalParkArea(
  override val id: Int? = null,
  override val name: String? = null,
  val names: List<Name>? = emptyList(),
  val pokemonEncounters: List<PalParkEncounterSpecies>? = emptyList(),
) : NamedModel

/**
 * A Pokémon species that can be encountered in a specific Pal Park area. See:
 * https://pokeapi.co/docs/v2#palparkencounterspecies
 *
 * @param baseScore The base score given to the player when this Pokémon is caught.
 * @param rate The base rate for encountering this Pokémon in this pal park area.
 * @param pokemonSpecies The Pokémon species being encountered.
 */
@Serializable
public data class PalParkEncounterSpecies(
  val baseScore: Int? = null,
  val rate: Int? = null,
  val pokemonSpecies: NamedAPIResource? = null, // PokemonSpecies
)

/**
 * A region is an organized area of the Pokémon world. Most often, the main difference between
 * regions is the species of Pokémon that can be encountered within them. See:
 * https://pokeapi.co/docs/v2#regions
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param locations A list of locations that can be found in this region.
 * @param mainGeneration The generation this region was introduced in.
 * @param names The name of this resource listed in different languages.
 * @param pokedexes A list of pokédexes that catalogue Pokémon in this region.
 * @param versionGroups A list of version groups where this region can be visited.
 */
@Serializable
public data class Region(
  override val id: Int? = null,
  override val name: String? = null,
  val locations: List<NamedAPIResource>? = emptyList(), // Location
  val mainGeneration: NamedAPIResource? = null, // Generation
  val names: List<Name>? = emptyList(),
  val pokedexes: List<NamedAPIResource>? = emptyList(), // Pokedex
  val versionGroups: List<NamedAPIResource>? = emptyList(), //VersionGroup
) : NamedModel
