package com.ultraluv.pokedev.network.model

import com.google.gson.annotations.SerializedName
import kotlinx.serialization.Serializable

/**
 * Abilities provide passive effects for Pokémon in battle or in the overworld. Pokémon have
 * multiple possible abilities but only one ability on each individual Pokémon. See:
 * https://pokeapi.co/docs/v2#abilities
 *
 * @param id The identifier for this ability resource.
 *        该特性的唯一标识符。
 * @param name The name for this ability resource.
 *        该特性的名称。
 * @param isMainSeries Whether or not this ability originated in the main series of the video games.
 *        此特性是否最初出现在主系列游戏中。
 * @param generation The generation this ability was introduced in.
 *        引入该特性的世代。
 * @param names The name of this ability listed in different languages.
 *        不同语言中该特性的名称。
 * @param effectEntries The effect of this ability listed in different languages.
 *        不同语言中该特性的效果描述。
 * @param effectChanges The list of past effects this ability has had across version groups.
 *        该特性在不同版本组中效果的历史变更列表。
 * @param flavorTextEntries The flavor text of this ability listed in different languages.
 *        不同语言中的特性说明文本。
 * @param pokemon A list of Pokémon that could potentially have this ability.
 *        可能拥有该特性的宝可梦列表。
 */
@Serializable
public data class Ability(
  override val id: Int? = null,
  override val name: String? = null,
  val isMainSeries: Boolean = false,
  val generation: NamedAPIResource? = null, // Generation
  val names: List<Name>? = emptyList(),
  val effectEntries: List<VerboseEffect>? = emptyList(),
  val effectChanges: List<AbilityEffectChange>? = emptyList(),
  val flavorTextEntries: List<AbilityFlavorText>? = emptyList(),
  val pokemon: List<AbilityPokemon>? = emptyList(),
) : NamedModel

/**
 * The effect of an ability listed in different version groups and languages. See:
 * https://pokeapi.co/docs/v2#abilityeffectchange
 *
 * @param effectEntries The effect text entries for this ability and version group.
 * @param versionGroup The version group for which the effect applies.
 */
@Serializable
public data class AbilityEffectChange(
  val effectEntries: List<Effect>? = emptyList(),
  val versionGroup: NamedAPIResource? = null, // VersionGroup
)

/**
 * The flavor text of an ability listed in different languages and version groups. See:
 * https://pokeapi.co/docs/v2#abilityflavortext
 *
 * @param flavorText The localized flavor text for an ability.
 * @param language The language this flavor text is in.
 * @param versionGroup The version group for which the flavor text applies.
 */
@Serializable
public data class AbilityFlavorText(
  val flavorText: String? = null,
  val language: NamedAPIResource? = null, // Language
  val versionGroup: NamedAPIResource? = null, // VersionGroup
)

/**
 * Pokémon that could potentially have this ability. See: https://pokeapi.co/docs/v2#abilitypokemon
 *
 * @param isHidden Whether or not this is a hidden ability for the referenced Pokémon.
 * @param slot The slot this ability occupies for the referenced Pokémon.
 * @param pokemon The Pokémon that has the referenced ability.
 */
@Serializable
public data class AbilityPokemon(
  val isHidden: Boolean = false,
  val slot: Int? = null,
  val pokemon: NamedAPIResource? = null, // PokemonVariety
)

/**
 * Characteristics help determine which stats are likely to be the highest for a Pokémon. See:
 * https://pokeapi.co/docs/v2#characteristics
 *
 * @param id The identifier for this characteristic resource.
 * @param geneModulo The remainder of the highest stat's IV divided by 5.
 * @param possibleValues A list of possible values for the highest stat.
 * @param descriptions The descriptions for this characteristic listed in different languages.
 */
@Serializable
public data class Characteristic(
  override val id: Int? = null,
  val geneModulo: Int? = null,
  val possibleValues: List<Int>? = emptyList(),
  val descriptions: List<Description>? = emptyList(),
) : Model

/**
 * Egg Groups are categories which determine which Pokémon are able to interbreed. See:
 * https://pokeapi.co/docs/v2#egggroups
 *
 * @param id The identifier for this egg group resource.
 * @param name The name for this egg group resource.
 * @param names The name of this egg group listed in different languages.
 * @param pokemonSpecies A list of all Pokémon species that are members of this egg group.
 */
@Serializable
public data class EggGroup(
  override val id: Int? = null,
  override val name: String? = null,
  val names: List<Name>? = emptyList(),
  val pokemonSpecies: List<NamedAPIResource>? = emptyList(), // PokemonSpecies
) : NamedModel

/**
 * Genders affect whether a Pokémon can breed and what moves it can learn. See:
 * https://pokeapi.co/docs/v2#genders
 *
 * @param id The identifier for this gender resource.
 * @param name The name for this gender resource.
 * @param pokemonSpeciesDetails A list of Pokémon species that can be this gender and how likely it
 *   is that they will be.
 * @param requiredForEvolution A list of Pokémon species that require this gender in order for a
 *   Pokémon to evolve into them.
 */
@Serializable
public data class Gender(
  override val id: Int? = null,
  override val name: String? = null,
  val pokemonSpeciesDetails: List<PokemonSpeciesGender>? = emptyList(),
  val requiredForEvolution: List<NamedAPIResource>? = emptyList(), // PokemonSpecies
) : NamedModel

/**
 * Pokémon species gender details. See: https://pokeapi.co/docs/v2#pokemonspeciesgender
 *
 * @param rate The chance of this Pokémon being female, in eighths; or -1 for genderless.
 * @param pokemonSpecies The Pokémon species this gender detail applies to.
 */
@Serializable
public data class PokemonSpeciesGender(
  val rate: Int? = null,
  val pokemonSpecies: NamedAPIResource? = null, // PokemonSpecies
)

/**
 * Growth rates determine how much experience Pokémon need to level up. See:
 * https://pokeapi.co/docs/v2#growthrates
 *
 * @param id The identifier for this growth rate resource.
 * @param name The name for this growth rate resource.
 * @param formula The formula used to calculate the rate at which the Pokémon levels up.
 * @param descriptions The descriptions for this growth rate listed in different languages.
 * @param levels A list of levels and the experience needed to reach them.
 * @param pokemonSpecies A list of Pokémon species that have this growth rate.
 */
@Serializable
public data class GrowthRate(
  override val id: Int? = null,
  override val name: String? = null,
  val formula: String? = null,
  val descriptions: List<Description>? = emptyList(),
  val levels: List<GrowthRateExperienceLevel>? = emptyList(),
  val pokemonSpecies: List<NamedAPIResource>? = emptyList(), // PokemonSpecies
) : NamedModel

/**
 * Experience required for a Pokémon to reach a certain level for a given growth rate. See:
 * https://pokeapi.co/docs/v2#growthrateexperiencelevel
 *
 * @param level The level gained.
 * @param experience The amount of experience required to reach the referenced level.
 */
@Serializable
public data class GrowthRateExperienceLevel(
  val level: Int? = null,
  val experience: Int? = null,
)

/**
 * Natures influence how a Pokémon's stats grow. See: https://pokeapi.co/docs/v2#natures
 *
 * @param id The identifier for this nature resource.
 * @param name The name for this nature resource.
 * @param decreasedStat The stat decreased by 10% in Pokémon with this nature.
 * @param increasedStat The stat increased by 10% in Pokémon with this nature.
 * @param hatesFlavor The flavor hated by Pokémon with this nature.
 * @param likesFlavor The flavor liked by Pokémon with this nature.
 * @param pokeathlonStatChanges A list of changes to Pokeathlon stats for Pokémon with this nature.
 * @param moveBattleStylePreferences A list of battle style preferences for Pokémon with this
 *   nature.
 * @param names The name of this nature listed in different languages.
 */
@Serializable
public data class Nature(
  override val id: Int? = null,
  override val name: String? = null,
  val decreasedStat: NamedAPIResource? = null, // Stat
  val increasedStat: NamedAPIResource? = null, // Stat
  val hatesFlavor: NamedAPIResource? = null, // BerryFlavor
  val likesFlavor: NamedAPIResource? = null, // BerryFlavor
  val pokeathlonStatChanges: List<NatureStatChange>? = emptyList(),
  val moveBattleStylePreferences: List<MoveBattleStylePreference>? = emptyList(),
  val names: List<Name>? = emptyList(),
) : NamedModel

/**
 * Change to a Pokeathlon stat for a given nature. See: https://pokeapi.co/docs/v2#naturestatchange
 *
 * @param maxChange The maximum amount of change to the referenced Pokeathlon stat.
 * @param pokeathlonStat The Pokeathlon stat being affected.
 */
@Serializable
public data class NatureStatChange(
  val maxChange: Int? = null,
  val pokeathlonStat: NamedAPIResource? = null,// PokeathlonStat
)

/**
 * Move battle style preferences for a given nature. See:
 * https://pokeapi.co/docs/v2#movebattlestylepreference
 *
 * @param lowHpPreference Chance of using the move style when HP is low.
 * @param highHpPreference Chance of using the move style when HP is high.
 * @param moveBattleStyle The move battle style.
 */
@Serializable
public data class MoveBattleStylePreference(
  val lowHpPreference: Int? = null,
  val highHpPreference: Int? = null,
  val moveBattleStyle: NamedAPIResource? = null, // MoveBattleStyle
)

/**
 * Pokeathlon stats are different qualities a Pokémon can have in the Pokeathlon competitions. See:
 * https://pokeapi.co/docs/v2#pokeathlonstat
 *
 * @param id The identifier for this Pokeathlon stat resource.
 * @param name The name for this Pokeathlon stat resource.
 * @param names The name of this Pokeathlon stat listed in different languages.
 * @param affectingNatures A set of natures and how they affect this Pokeathlon stat.
 */
@Serializable
public data class PokeathlonStat(
  override val id: Int? = null,
  override val name: String? = null,
  val names: List<Name>? = emptyList(),
  val affectingNatures: NaturePokeathlonStatEffectSets? = null,
) : NamedModel

/**
 * A set of natures and how they affect a Pokeathlon stat. See:
 * https://pokeapi.co/docs/v2#naturepokeathlonstataffectsets
 *
 * @param increase Natures that increase the referenced Pokeathlon stat and by how much.
 * @param decrease Natures that decrease the referenced Pokeathlon stat and by how much.
 */
@Serializable
public data class NaturePokeathlonStatEffectSets(
  val increase: List<NaturePokeathlonStatEffect>? = emptyList(),
  val decrease: List<NaturePokeathlonStatEffect>? = emptyList(),
)

/**
 * Nature and the amount it affects a Pokeathlon stat. See:
 * https://pokeapi.co/docs/v2#naturepokeathlonstataffect
 *
 * @param maxChange The maximum amount of change to the referenced Pokeathlon stat.
 * @param nature The nature that affects the referenced Pokeathlon stat.
 */
@Serializable
public data class NaturePokeathlonStatEffect(
  val maxChange: Int? = null,
  val nature: NamedAPIResource? = null, // Nature
)

/**
 * Pokémon are the creatures that inhabit the world of the Pokémon games. They have a variety of
 * stats, abilities, and forms. See: https://pokeapi.co/docs/v2#pokemon
 *
 * @param id The identifier for this Pokémon resource.
 * @param name The name for this Pokémon resource.
 * @param baseExperience The base experience gained for defeating this Pokémon.
 * @param height The height of this Pokémon in decimetres.
 * @param isDefault Whether this is the default variety of the Pokémon.
 * @param order The order for sorting. Almost national order, except families are grouped together.
 * @param weight The weight of this Pokémon in hectograms.
 * @param species The species this Pokémon belongs to.
 * @param abilities A list of abilities this Pokémon could potentially have.
 * @param forms A list of forms this Pokémon can take.
 * @param gameIndices A list of game indices relevant to this Pokémon.
 * @param heldItems A list of items this Pokémon may be holding when encountered.
 * @param moves A list of moves this Pokémon can learn.
 * @param stats A list of base stat values for this Pokémon.
 * @param types A list of types this Pokémon has.
 * @param pastTypes A list of types this Pokémon had in previous generations.
 * @param pastAbilities A list of abilities this Pokémon had in previous generations.
 * @param cries The cries for this Pokémon.
 * @param sprites A set of sprites used to depict this Pokémon in the game.
 */
@Serializable
public data class PokemonVariety(
  override val id: Int? = null,
  override val name: String? = null,
  val baseExperience: Int? = null,
  val height: Int? = null,
  val isDefault: Boolean = false,
  val order: Int? = null,
  val weight: Int? = null,
  val species: NamedAPIResource? = null, // PokemonSpecies
  val abilities: List<PokemonAbility>? = emptyList(),
  val forms: List<NamedAPIResource>? = emptyList(), // PokemonForm
  val gameIndices: List<VersionGameIndex>? = emptyList(),
  val heldItems: List<PokemonHeldItem>? = emptyList(),
  val locationAreaEncounters: String? = null,
  val moves: List<PokemonMove>? = emptyList(),
  val stats: List<PokemonStat>? = emptyList(),
  val types: List<PokemonType>? = emptyList(),
  val pastTypes: List<PokemonPastType>? = emptyList(),
  val pastAbilities: List<PokemonPastAbility>? = emptyList(),
  val cries: PokemonCries? = null,
  val sprites: PokemonSprites? = null,
) : NamedModel

/**
 * Sprites are images used to depict Pokémon in the game. See:
 * https://pokeapi.co/docs/v2#pokemonsprites
 *
 * @param backDefault The default back sprite for this Pokémon.
 * @param backShiny The shiny back sprite for this Pokémon.
 * @param frontDefault The default front sprite for this Pokémon.
 * @param frontShiny The shiny front sprite for this Pokémon.
 * @param backFemale The female back sprite for this Pokémon.
 * @param backShinyFemale The female shiny back sprite for this Pokémon.
 * @param frontFemale The female front sprite for this Pokémon.
 * @param frontShinyFemale The female shiny front sprite for this Pokémon.
 * @param other Other sprites for this Pokémon.
 * @param versions Sprites for this Pokémon in different versions.
 */
@Serializable
public data class PokemonSprites(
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

/**
 * Other sprites for a Pokémon, such as Dream World and official artwork. See:
 * https://pokeapi.co/docs/v2#pokemonsprites
 *
 * @param dreamWorld Dream World sprites.
 * @param home Home sprites.
 * @param officialArtwork Official artwork sprites.
 * @param showdown Showdown sprites.
 */
@Serializable
public data class OtherGameSprites(
  val dreamWorld: GameSprites? = null,
  val home: GameSprites? = null,
  @SerializedName("official-artwork")
  val officialArtwork: GameSprites? = null,
  val showdown: GameSprites? = null,
)

/**
 * Sprites for a Pokémon in different game versions. See: https://pokeapi.co/docs/v2#pokemonsprites
 *
 * @param generationI Sprites for Generation I games.
 * @param generationIi Sprites for Generation II games.
 * @param generationIii Sprites for Generation III games.
 * @param generationIv Sprites for Generation IV games.
 * @param generationV Sprites for Generation V games.
 * @param generationVi Sprites for Generation VI games.
 * @param generationVii Sprites for Generation VII games.
 * @param generationViii Sprites for Generation VIII games.
 */
@Serializable
public data class VersionGameSprites(
  @SerializedName("generation-i") val generationI: GenerationIGameSprites? = null,
  @SerializedName("generation-ii") val generationIi: GenerationIiGameSprites? = null,
  @SerializedName("generation-iii") val generationIii: GenerationIiiGameSprites? = null,
  @SerializedName("generation-iv") val generationIv: GenerationIvGameSprites? = null,
  @SerializedName("generation-v") val generationV: GenerationVGameSprites? = null,
  @SerializedName("generation-vi") val generationVi: GenerationViGameSprites? = null,
  @SerializedName("generation-vii") val generationVii: GenerationViiGameSprites? = null,
  @SerializedName("generation-viii") val generationViii: GenerationViiiGameSprites? = null,
)

@Serializable
public data class GenerationIGameSprites(
  @SerializedName("red-blue") val redBlue: GameSprites? = null,
  val yellow: GameSprites? = null,
)

@Serializable
public data class GenerationIiGameSprites(
  val crystal: GameSprites? = null,
  val gold: GameSprites? = null,
  val silver: GameSprites? = null,
)

@Serializable
public data class GenerationIiiGameSprites(
  val emerald: GameSprites? = null,
  @SerializedName("firered-leafgreen") val fireredLeafgreen: GameSprites? = null,
  @SerializedName("ruby-sapphire") val rubySapphire: GameSprites? = null,
)

@Serializable
public data class GenerationIvGameSprites(
  @SerializedName("diamond-pearl") val diamondPearl: GameSprites? = null,
  @SerializedName("heartgold-soulsilver") val heartgoldSoulsilver: GameSprites? = null,
  val platinum: GameSprites? = null,
)

@Serializable
public data class GenerationVGameSprites(
  @SerializedName("black-white") val blackWhite: BlackWhiteSprites? = null,
)

@Serializable
public data class BlackWhiteSprites(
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

@Serializable
public data class GenerationViGameSprites(
  @SerializedName("omegaruby-alphasapphire") val omegaRubyAlphaSapphire: GameSprites? = null,
  @SerializedName("x-y") val xY: GameSprites? = null,
)

@Serializable
public data class GenerationViiGameSprites(
  val icons: GameSprites? = null,
  @SerializedName("ultra-sun-ultra-moon") val ultraSunUltraMoon: GameSprites? = null,
)

@Serializable
public data class GenerationViiiGameSprites(
  val icons: GameSprites? = null,
)

/**
 * All available sprites for a Pokémon in a specific game or context. Each game will only have a
 * subset of these sprites present. See: https://pokeapi.co/docs/v2#pokemonsprites
 */
@Serializable
public data class GameSprites(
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

/**
 * Details about a Pokémon's ability, including whether it is hidden and its slot. See:
 * https://pokeapi.co/docs/v2#pokemonability
 *
 * @param isHidden Whether or not this is a hidden ability.
 * @param slot The slot this ability occupies for the Pokémon.
 * @param ability The ability the Pokémon may have.
 */
@Serializable
public data class PokemonAbility(
  val isHidden: Boolean = false,
  val slot: Int? = null,
  val ability: NamedAPIResource? = null, // Ability
)

/**
 * Items that a Pokémon may be holding when encountered. See:
 * https://pokeapi.co/docs/v2#pokemonhelditem
 *
 * @param item The item the Pokémon may be holding.
 * @param versionDetails The details of the version in which the item is held.
 */
@Serializable
public data class PokemonHeldItem(
  val item: NamedAPIResource? = null, // Item
  val versionDetails: List<PokemonHeldItemVersion>? = emptyList(),
)

/**
 * The details of the version in which a Pokémon may be holding an item. See:
 * https://pokeapi.co/docs/v2#pokemonhelditemversion
 *
 * @param version The version in which the item is held.
 * @param rarity The rarity of the held item in the version.
 */
@Serializable
public data class PokemonHeldItemVersion(
  val version: NamedAPIResource? = null, // Version
  val rarity: Int? = null,
)

/**
 * Moves that a Pokémon can learn. See: https://pokeapi.co/docs/v2#pokemonmove
 *
 * @param move The move the Pokémon can learn.
 * @param versionGroupDetails The details of the version group in which the move can be learned.
 */
@Serializable
public data class PokemonMove(
  val move: NamedAPIResource? = null, // Move
  val versionGroupDetails: List<PokemonMoveVersion>? = emptyList(),
)

/**
 * Details about how a Pokémon can learn a move in a specific version group. See:
 * https://pokeapi.co/docs/v2#pokemonmoveversion
 *
 * @param moveLearnMethod The method by which the Pokémon can learn the move.
 * @param versionGroup The version group in which the move can be learned.
 * @param levelLearnedAt The level at which the Pokémon learns the move, if applicable.
 * @param order The order in which the move is learned, if applicable.
 */
@Serializable
public data class PokemonMoveVersion(
  val moveLearnMethod: NamedAPIResource? = null, // MoveLearnMethod
  val versionGroup: NamedAPIResource? = null, // VersionGroup
  val levelLearnedAt: Int? = null,
  val order: Int? = null,
)

/**
 * Base stats for a Pokémon. See: https://pokeapi.co/docs/v2#pokemonstat
 *
 * @param stat The stat the value applies to.
 * @param effort The effort points (EVs) provided by this Pokémon for the stat.
 * @param baseStat The base value of the stat.
 */
@Serializable
public data class PokemonStat(
  val stat: NamedAPIResource? = null, // Stat
  val effort: Int? = null,
  val baseStat: Int? = null,
)

/**
 * The type of a Pokémon and its slot. See: https://pokeapi.co/docs/v2#pokemontype
 *
 * @param slot The order the Pokémon's types are listed in.
 * @param type The type the Pokémon has.
 */
@Serializable
public data class PokemonType(
  val slot: Int? = null,
  val type: NamedAPIResource? = null, // Type
)

/**
 * The types a Pokémon had in a previous generation. See: https://pokeapi.co/docs/v2#pokemonpasttype
 *
 * @param generation The generation in which the Pokémon had the listed types.
 * @param types The types the Pokémon had in that generation.
 */
@Serializable
public data class PokemonPastType(
  val generation: NamedAPIResource? = null, // Generation
  val types: List<PokemonType>? = emptyList(),
)

/**
 * The abilities a Pokémon had in a previous generation. See:
 * https://pokeapi.co/docs/v2#pokemonpastability
 *
 * @param generation The generation in which the Pokémon had the listed abilities.
 * @param abilities The abilities the Pokémon had in that generation.
 */
@Serializable
public data class PokemonPastAbility(
  val generation: NamedAPIResource? = null, // Generation
  val abilities: List<PokemonAbility>? = emptyList(),
)

/**
 * The cries for a Pokémon. See: https://pokeapi.co/docs/v2#pokemoncries
 *
 * @param latest The latest cry for this Pokémon.
 * @param legacy The legacy cry for this Pokémon, if any.
 */
@Serializable
public data class PokemonCries(
  val latest: String? = null,
  val legacy: String? = null,
)

/**
 * Details about a Pokémon's encounters in a location area. See:
 * https://pokeapi.co/docs/v2#locationareaencounter
 *
 * @param locationArea The location area where the Pokémon can be encountered.
 * @param versionDetails The details of the encounter in each version.
 */
@Serializable
public data class LocationAreaEncounter(
  val locationArea: NamedAPIResource? = null, // LocationArea
  val versionDetails: List<VersionEncounterDetail>? = emptyList(),
)

/**
 * Colors are used for categorizing Pokémon for search purposes. See:
 * https://pokeapi.co/docs/v2#pokemoncolor
 *
 * @param id The identifier for this Pokémon color resource.
 * @param name The name for this Pokémon color resource.
 * @param names The name of this Pokémon color listed in different languages.
 * @param pokemonSpecies A list of the Pokémon species that have this color.
 */
@Serializable
public data class PokemonColor(
  override val id: Int? = null,
  override val name: String? = null,
  val names: List<Name>? = emptyList(),
  val pokemonSpecies: List<NamedAPIResource>? = emptyList(), // PokemonSpecies
) : NamedModel

/**
 * Some Pokémon may appear in one of multiple, visually different forms. These differences are
 * purely cosmetic. For variations within a Pokémon species, which do differ in more than just
 * visuals, the 'Pokémon' entity is used to represent such a variety. See:
 * https://pokeapi.co/docs/v2#pokemonform
 *
 * @param id The identifier for this form resource.
 * @param name The name for this form resource.
 * @param order The order in which forms should be sorted within all forms.
 * @param formOrder The order in which forms should be sorted within a species' forms.
 * @param isDefault True if this form is the default form for the Pokémon.
 * @param isBattleOnly Whether or not this form can only happen during battle.
 * @param isMega Whether or not this form is a mega form.
 * @param formName The name of this form.
 * @param pokemon The Pokémon that can take on this form.
 * @param types The form specific type of this Pokémon form.
 * @param sprites A set of sprites used to depict this Pokémon form in the game.
 * @param versionGroup The version group this Pokémon form was introduced in.
 * @param names The form specific form name of this Pokémon form, or empty if the form does not have
 *   a specific name.
 * @param formNames The form specific form name of this Pokémon form, or empty if the form does not
 *   have a specific name.
 */
@Serializable
public data class PokemonForm(
  override val id: Int? = null,
  override val name: String? = null,
  val order: Int? = null,
  val formOrder: Int? = null,
  val isDefault: Boolean = false,
  val isBattleOnly: Boolean = false,
  val isMega: Boolean = false,
  val formName: String? = null,
  val pokemon: NamedAPIResource? = null, // PokemonVariety
  val types: List<PokemonType>? = emptyList(),
  val sprites: PokemonFormSprites? = null,
  val versionGroup: NamedAPIResource? = null, // VersionGroup
  val names: List<Name>? = emptyList(),
  val formNames: List<Name>? = emptyList(),
) : NamedModel

/**
 * Sprites used to depict a Pokémon form. See: https://pokeapi.co/docs/v2#pokemonformsprites
 *
 * @param backDefault The default back sprite for this Pokémon form.
 * @param backFemale The female back sprite for this Pokémon form.
 * @param backShiny The shiny back sprite for this Pokémon form.
 * @param backShinyFemale The female shiny back sprite for this Pokémon form.
 * @param frontDefault The default front sprite for this Pokémon form.
 * @param frontFemale The female front sprite for this Pokémon form.
 * @param frontShiny The shiny front sprite for this Pokémon form.
 * @param frontShinyFemale The female shiny front sprite for this Pokémon form.
 */
@Serializable
public data class PokemonFormSprites(
  val backDefault: String? = null,
  val backFemale: String? = null,
  val backShiny: String? = null,
  val backShinyFemale: String? = null,
  val frontDefault: String? = null,
  val frontFemale: String? = null,
  val frontShiny: String? = null,
  val frontShinyFemale: String? = null,
)

/**
 * Habitats are generally different terrain Pokémon can be found in but can also be structures like
 * buildings. See: https://pokeapi.co/docs/v2#pokemonhabitat
 *
 * @param id The identifier for this Pokémon habitat resource.
 * @param name The name for this Pokémon habitat resource.
 * @param names The name of this Pokémon habitat listed in different languages.
 * @param pokemonSpecies A list of the Pokémon species that can be found in this habitat.
 */
@Serializable
public data class PokemonHabitat(
  override val id: Int? = null,
  override val name: String? = null,
  val names: List<Name>? = emptyList(),
  val pokemonSpecies: List<NamedAPIResource>? = emptyList(), // PokemonSpecies
) : NamedModel

/**
 * Shapes are used to determine a Pokémon's appearance and for search purposes. See:
 * https://pokeapi.co/docs/v2#pokemonshape
 *
 * @param id The identifier for this Pokémon shape resource.
 * @param name The name for this Pokémon shape resource.
 * @param awesomeNames The "scientific" name of this Pokémon shape listed in different languages.
 * @param names The name of this Pokémon shape listed in different languages.
 * @param pokemonSpecies A list of the Pokémon species that have this shape.
 */
@Serializable
public data class PokemonShape(
  override val id: Int? = null,
  override val name: String? = null,
  val awesomeNames: List<AwesomeName>? = emptyList(),
  val names: List<Name>? = emptyList(),
  val pokemonSpecies: List<NamedAPIResource>? = emptyList(), // PokemonSpecies
) : NamedModel

/**
 * The "scientific" name of a Pokémon shape. See: https://pokeapi.co/docs/v2#awesomename
 *
 * @param awesomeName The localized "scientific" name for a Pokémon shape.
 * @param language The language this "scientific" name is in.
 */
@Serializable
public data class AwesomeName(
  val awesomeName: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * A Pokémon Species forms the basis for at least one Pokémon. Attributes of a Pokémon species are
 * shared across all varieties of Pokémon within the species. A good example is Wormadam; Wormadam
 * is the species which can be found in three different varieties, Wormadam-Trash, Wormadam-Sandy
 * and Wormadam-Plant. See: https://pokeapi.co/docs/v2#pokemonspecies
 *
 * @param id The identifier for this Pokémon species resource.
 * @param name The name for this Pokémon species resource.
 * @param order The order in which species should be sorted.
 * @param genderRate The chance of this Pokémon being female, in eighths; or -1 for genderless.
 * @param captureRate The base capture rate; up to 255.
 * @param baseHappiness The base happiness when caught by a normal Pokéball; up to 255.
 * @param isBaby Whether or not this is a baby Pokémon.
 * @param isLegendary Whether or not this is a legendary Pokémon.
 * @param isMythical Whether or not this is a mythical Pokémon.
 * @param hatchCounter Initial hatch counter: one must walk 255 × (hatch_counter + 1) steps before
 *   this Pokémon's egg hatches, unless utilizing bonuses like Flame Body's.
 * @param hasGenderDifferences Whether or not this Pokémon has visual gender differences.
 * @param formsSwitchable Whether or not this Pokémon has multiple forms and can switch between
 *   them.
 * @param growthRate The growth rate for this Pokémon species.
 * @param pokedexNumbers A list of Pokedexes and the indexes reserved within them for this Pokémon
 *   species.
 * @param eggGroups A list of egg groups this Pokémon species is a member of.
 * @param color The color of this Pokémon for Pokedex search.
 * @param shape The shape of this Pokémon for Pokedex search.
 * @param evolvesFromSpecies The Pokémon species that evolves into this one.
 * @param evolutionChain The evolution chain this Pokémon species is a member of.
 * @param habitat The habitat this Pokémon species can be encountered in.
 * @param generation The generation this Pokémon species was introduced in.
 * @param names The name of this Pokémon species listed in different languages.
 * @param palParkEncounters A list of encounters that can be had with this Pokémon species in pal
 *   park.
 * @param formDescriptions The form descriptions for this Pokémon species.
 * @param genera The genera of this Pokémon species listed in multiple languages.
 * @param varieties A list of the Pokémon that exist within this Pokémon species.
 * @param flavorTextEntries A list of flavor text entries for this Pokémon species.
 */
@Serializable
public data class PokemonSpecies(
  override val id: Int? = null,
  override val name: String? = null,
  val order: Int? = null,
  val genderRate: Int? = null,
  val captureRate: Int? = null,
  val baseHappiness: Int? = null,
  val isBaby: Boolean = false,
  val isLegendary: Boolean = false,
  val isMythical: Boolean = false,
  val hatchCounter: Int? = null,
  val hasGenderDifferences: Boolean = false,
  val formsSwitchable: Boolean = false,
  val growthRate: NamedAPIResource? = null, // GrowthRate
  val pokedexNumbers: List<PokemonSpeciesDexEntry>? = emptyList(),
  val eggGroups: List<NamedAPIResource>? = emptyList(), // EggGroup
  val color: NamedAPIResource? = null, // PokemonColor
  val shape: NamedAPIResource? = null, // PokemonShape
  val evolvesFromSpecies: NamedAPIResource? = null, // PokemonSpecies
  val evolutionChain: APIResource? = null, // EvolutionChain
  val habitat: NamedAPIResource? = null, // PokemonHabitat
  val generation: NamedAPIResource? = null, // Generation
  val names: List<Name>? = emptyList(),
  val palParkEncounters: List<PalParkEncounterArea>? = emptyList(),
  val formDescriptions: List<Description>? = emptyList(),
  val genera: List<Genus>? = emptyList(),
  val varieties: List<PokemonSpeciesVariety>? = emptyList(),
  val flavorTextEntries: List<PokemonSpeciesFlavorText>? = emptyList(),
) : NamedModel

/**
 * Flavor text entries for a Pokémon species. See: https://pokeapi.co/docs/v2#flavortext
 *
 * @param flavorText The localized flavor text for a Pokémon species.
 * @param language The language this flavor text is in.
 * @param version The version this flavor text is extracted from.
 */
@Serializable
public data class PokemonSpeciesFlavorText(
  val flavorText: String? = null,
  val language: NamedAPIResource? = null, // Language
  val version: NamedAPIResource? = null, // Version
)

/**
 * The genus of a Pokémon species listed in different languages. See:
 * https://pokeapi.co/docs/v2#genus
 *
 * @param genus The localized genus for a Pokémon species.
 * @param language The language this genus is in.
 */
@Serializable
public data class Genus(
  val genus: String? = null,
  val language: NamedAPIResource? = null, // Language
)

/**
 * The Pokédex number of a Pokémon species in a specific Pokédex. See:
 * https://pokeapi.co/docs/v2#pokemonspeciesdexentry
 *
 * @param entryNumber The index number within the referenced Pokédex.
 * @param pokedex The Pokédex the referenced Pokémon species can be found in.
 */
@Serializable
public data class PokemonSpeciesDexEntry(
  val entryNumber: Int? = null,
  val pokedex: NamedAPIResource? = null, // Pokedex
)

/**
 * Areas used for grouping Pokémon encounters in Pal Park. See:
 * https://pokeapi.co/docs/v2#palparkencounterarea
 *
 * @param baseScore The base score given to the player when the referenced Pokémon is caught during
 *   a pal park run.
 * @param rate The base rate for encountering the referenced Pokémon in this pal park area.
 * @param area The pal park area where this encounter happens.
 */
@Serializable
public data class PalParkEncounterArea(
  val baseScore: Int? = null,
  val rate: Int? = null,
  val area: NamedAPIResource? = null, // PalParkArea
)

/**
 * Pokémon that exist within a species. See: https://pokeapi.co/docs/v2#pokemonspeciesvariety
 *
 * @param isDefault Whether this variety is the default variety.
 * @param variety The Pokémon variety.
 */
@Serializable
public data class PokemonSpeciesVariety(
  val isDefault: Boolean = false,
  @SerializedName("pokemon") val variety: NamedAPIResource? = null, // PokemonVariety
)

/**
 * Stats determine certain aspects of battles. Each Pokémon has a value for each stat which grows as
 * they gain levels and can be altered momentarily by effects in battles. See:
 * https://pokeapi.co/docs/v2#stats
 *
 * @param id The identifier for this stat resource.
 * @param name The name for this stat resource.
 * @param gameIndex ID the games use for this stat.
 * @param isBattleOnly Whether this stat only exists within a battle.
 * @param affectingMoves A detail of moves which affect this stat and how they affect it.
 * @param affectingNatures A detail of natures which affect this stat and how they affect it.
 * @param characteristics A list of characteristics that are set on a Pokémon when its highest base
 *   stat is this stat.
 * @param moveDamageClass The class of damage this stat is directly related to.
 * @param names The name of this stat listed in different languages.
 */
@Serializable
public data class Stat(
  override val id: Int? = null,
  override val name: String? = null,
  val gameIndex: Int? = null,
  val isBattleOnly: Boolean = false,
  val affectingMoves: MoveStatAffectSets? = null,
  val affectingNatures: NatureStatAffectSets? = null,
  val characteristics: List<APIResource>? = emptyList(), // Characteristic
  val moveDamageClass: NamedAPIResource? = null, // MoveDamageClass
  val names: List<Name>? = emptyList(),
) : NamedModel

/**
 * A set of moves that affect a stat and how they affect it. See:
 * https://pokeapi.co/docs/v2#movestataffectsets
 *
 * @param increase Moves that increase the stat and by how much.
 * @param decrease Moves that decrease the stat and by how much.
 */
@Serializable
public data class MoveStatAffectSets(
  val increase: List<MoveStatAffect>? = emptyList(),
  val decrease: List<MoveStatAffect>? = emptyList(),
)

/**
 * A move that affects a stat and how it affects it. See: https://pokeapi.co/docs/v2#movestataffect
 *
 * @param change The amount of change to the stat.
 * @param move The move that affects this stat.
 */
@Serializable
public data class MoveStatAffect(
  val change: Int? = null,
  val move: NamedAPIResource? = null, // Move
)

/**
 * A set of natures that affect a stat and how they affect it. See:
 * https://pokeapi.co/docs/v2#naturestataffectsets
 *
 * @param increase Natures that increase the stat.
 * @param decrease Natures that decrease the stat.
 */
@Serializable
public data class NatureStatAffectSets(
  val increase: List<NamedAPIResource>? = emptyList(), // Nature
  val decrease: List<NamedAPIResource>? = emptyList(), // Nature
)

/**
 * Types are properties for Pokémon and their moves. Each type has three properties: which types of
 * Pokémon it is super effective against, which types of Pokémon it is not very effective against,
 * and which types of Pokémon it is completely ineffective against. See:
 * https://pokeapi.co/docs/v2#types
 *
 * @param id The identifier for this type resource.
 * @param name The name for this type resource.
 * @param damageRelations A detail of how effective this type is toward others and vice versa.
 * @param pastDamageRelations A list of details of how effective this type was toward others and
 *   vice versa in previous generations.
 * @param gameIndices A list of game indices relevent to this item by generation.
 * @param generation The generation this type was introduced in.
 * @param moveDamageClass The class of damage inflicted by this type.
 * @param names The name of this type listed in different languages.
 * @param pokemon A list of details of Pokémon that have this type.
 * @param moves A list of moves that have this type.
 * @param sprites Sprites for this type.
 */
@Serializable
public data class Type(
  override val id: Int? = null,
  override val name: String? = null,
  val damageRelations: TypeRelations? = null,
  val pastDamageRelations: List<TypePastDamageRelation>? = emptyList(),
  val gameIndices: List<GenerationGameIndex>? = emptyList(),
  val generation: NamedAPIResource? = null, // Generation
  val moveDamageClass: NamedAPIResource? = null, // MoveDamageClass
  val names: List<Name>? = emptyList(),
  val pokemon: List<TypePokemon>? = emptyList(),
  val moves: List<NamedAPIResource>? = emptyList(), // Move
  val sprites: VersionTypeSprites? = null,
) : NamedModel

@Serializable
public data class VersionTypeSprites(
  @SerializedName("generation-iii") val generationIii: GenerationIiiTypeSprites? = null,
  @SerializedName("generation-iv") val generationIv: GenerationIvTypeSprites? = null,
  @SerializedName("generation-v") val generationV: GenerationVTypeSprites? = null,
  @SerializedName("generation-vi") val generationVi: GenerationViTypeSprites? = null,
  @SerializedName("generation-vii") val generationVii: GenerationViiTypeSprites? = null,
  @SerializedName("generation-viii") val generationViii: GenerationViiiTypeSprites? = null,
  @SerializedName("generation-ix") val generationIx: GenerationIxTypeSprites? = null,
)

@Serializable
public data class GenerationIiiTypeSprites(
  val colosseum: TypeSprites? = null,
  val emerald: TypeSprites? = null,
  @SerializedName("firered-leafgreen") val fireredLeafgreen: TypeSprites? = null,
  @SerializedName("ruby-saphire") val rubySaphire: TypeSprites? = null, // ruby-sapphire WhatTheFuck[-.-]
  val xd: TypeSprites? = null,
)

@Serializable
public data class GenerationIvTypeSprites(
  @SerializedName("diamond-pearl") val diamondPearl: TypeSprites? = null,
  @SerializedName("heartgold-soulsilver") val heartgoldSoulsilver: TypeSprites? = null,
  val platinum: TypeSprites? = null,
)

@Serializable
public data class GenerationVTypeSprites(
  @SerializedName("black-2-white-2") val black2White2: TypeSprites? = null,
  @SerializedName("black-white") val blackWhite: TypeSprites? = null,
)

@Serializable
public data class GenerationViTypeSprites(
  @SerializedName("omega-ruby-alpha-sapphire") val omegaRubyAlphaSapphire: TypeSprites? = null,
  @SerializedName("x-y") val xY: TypeSprites? = null,
)

@Serializable
public data class GenerationViiTypeSprites(
  @SerializedName("lets-go-pikachu-lets-go-eevee") val letsGoPikachuLetsGoEevee: TypeSprites? = null,
  @SerializedName("sun-moon") val sunMoon: TypeSprites? = null,
  @SerializedName("ultra-sun-ultra-moon") val ultraSunUltraMoon: TypeSprites? = null,
)

@Serializable
public data class GenerationViiiTypeSprites(
  @SerializedName("brilliant-diamond-and-shining-pearl")
  val brilliantDiamondAndShiningPearl: TypeSprites? = null,
  @SerializedName("legends-arceus") val legendsArceus: TypeSprites? = null,
  @SerializedName("sword-shield") val swordShield: TypeSprites? = null,
)

@Serializable
public data class GenerationIxTypeSprites(
  @SerializedName("scarlet-violet") val scarletViolet: TypeSprites? = null,
)

@Serializable
public data class TypeSprites(
  val nameIcon: String? = null,
)

/**
 * Details of Pokémon that have a specific type. See: https://pokeapi.co/docs/v2#typepokemon
 *
 * @param slot The order the Pokémon's types are listed in.
 * @param pokemon The Pokémon that has this type.
 */
@Serializable
public data class TypePokemon(
  val slot: Int? = null,
  val pokemon: NamedAPIResource? = null, // PokemonVariety
)

/**
 * A detail of how effective this type is toward others and vice versa. See:
 * https://pokeapi.co/docs/v2#typerelations
 *
 * @param noDamageTo A list of types this type has no effect on.
 * @param halfDamageTo A list of types this type is not very effective against.
 * @param doubleDamageTo A list of types this type is very effective against.
 * @param noDamageFrom A list of types that have no effect on this type.
 * @param halfDamageFrom A list of types that are not very effective against this type.
 * @param doubleDamageFrom A list of types that are very effective against this type.
 */
@Serializable
public data class TypeRelations(
  val noDamageTo: List<NamedAPIResource>? = emptyList(), // Type
  val halfDamageTo: List<NamedAPIResource>? = emptyList(), // Type
  val doubleDamageTo: List<NamedAPIResource>? = emptyList(), // Type
  val noDamageFrom: List<NamedAPIResource>? = emptyList(), // Type
  val halfDamageFrom: List<NamedAPIResource>? = emptyList(), // Type
  val doubleDamageFrom: List<NamedAPIResource>? = emptyList(), // Type
)

/**
 * Details of how effective this type was toward others and vice versa in previous generations. See:
 * https://pokeapi.co/docs/v2#typepastdamagerelation
 *
 * @param generation The generation in which the damage relations applied.
 * @param damageRelations The damage relations that applied in the referenced generation.
 */
@Serializable
public data class TypePastDamageRelation(
  val generation: NamedAPIResource? = null, // Generation
  val damageRelations: TypeRelations? = null,
)