package com.ultraluv.pokedev.network.model

import kotlinx.serialization.Serializable

/**
 * An item is an object in the games which the player can pick up, keep in their bag, and use in
 * some manner. They have various uses, including healing, powering up, helping catch Pokémon, or to
 * access a new area. See: https://pokeapi.co/docs/v2#items
 *
 * @param id The identifier for this resource.
 *        该资源的唯一标识符。
 * @param name The name for this resource.
 *        该资源的名称。
 * @param cost The price of this item in stores.
 *        商店中该道具的价格。
 * @param flingPower The power of the move Fling when used with this item.
 *        在使用招式“投掷”时，该道具的威力。
 * @param flingEffect The effect of the move Fling when used with this item.
 *        在使用招式“投掷”时，该道具的效果。
 * @param attributes A list of attributes this item has.
 *        该道具所具有的属性列表。
 * @param category The category of items this item falls into.
 *        该道具所属的类别。
 * @param effectEntries The effect of this item listed in different languages.
 *        该道具在不同语言下的效果描述。
 * @param flavorTextEntries The flavor text of this item listed in different languages.
 *        该道具在不同语言下的说明文本。
 * @param gameIndices A list of game indices relevent to this item by generation.
 *        按世代划分的、与该道具相关的游戏索引列表。
 * @param names The name of this item listed in different languages.
 *        该道具在不同语言下的名称。
 * @param heldByPokemon A list of Pokémon that might be found in the wild holding this item.
 *        在野外可能携带该道具的宝可梦列表。
 * @param babyTriggerFor An evolution chain this item requires to produce a baby during mating.
 *        某些宝可梦繁殖时，需要该道具才能触发的进化链。
 * @param sprites A set of sprites used to depict this item in the game.
 *        游戏中用于显示该道具的一组图像资源。
 * @param machines A list of the machines related to this item.
 *        与该道具相关的招式学习机或秘传机列表。
 */
@Serializable
public data class Item(
  override val id: Int? = null,
  override val name: String? = null,
  val cost: Int? = null,
  val flingPower: Int? = null,
  val flingEffect: NamedAPIResource? = null, // ItemFlingEffect
  val attributes: List<NamedAPIResource>? = emptyList(), // ItemAttribute
  val category: NamedAPIResource? = null, // ItemCategory
  val effectEntries: List<VerboseEffect>? = emptyList(),
  val flavorTextEntries: List<VersionGroupFlavorText>? = emptyList(),
  val gameIndices: List<GenerationGameIndex>? = emptyList(),
  val names: List<Name>? = emptyList(),
  val heldByPokemon: List<ItemHolderPokemon>? = emptyList(),
  val babyTriggerFor: APIResource? = null, // EvolutionChain
  val sprites: ItemSprites? = null,
  val machines: List<MachineVersionDetail>? = emptyList(),
) : NamedModel

/**
 * The sprites used to depict an item in the game. See: https://pokeapi.co/docs/v2#itemsprites
 *
 * @param default The default depiction of this item.
 */
@Serializable
public data class ItemSprites(
  val default: String? = null,
)

/**
 * A Pokémon that may be found in the wild holding an item. See:
 * https://pokeapi.co/docs/v2#itemholderpokemon
 *
 * @param pokemon The Pokémon that holds this item.
 * @param versionDetails The details for the version that this item is held in by the Pokémon.
 */
@Serializable
public data class ItemHolderPokemon(
  val pokemon: NamedAPIResource? = null, // PokemonVariety
  val versionDetails: List<ItemHolderPokemonVersionDetail>? = emptyList(),
)

/**
 * The details of the version in which a Pokémon holds an item. See:
 * https://pokeapi.co/docs/v2#itemholderpokemonversiondetail
 *
 * @param rarity How often this Pokémon holds this item in the wild.
 * @param version The version in which the Pokémon holds the item.
 */
@Serializable
public data class ItemHolderPokemonVersionDetail(
  val rarity: Int? = null,
  val version: NamedAPIResource? = null, // Version
)

/**
 * Natural attributes of items, such as being countable or being usable in battle. See:
 * https://pokeapi.co/docs/v2#item-attributes
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param items A list of items that have this attribute.
 * @param names The name of this resource listed in different languages.
 * @param descriptions The description of this resource listed in different languages.
 */
@Serializable
public data class ItemAttribute(
  override val id: Int? = null,
  override val name: String? = null,
  val items: List<NamedAPIResource>? = emptyList(), // Item
  val names: List<Name>? = emptyList(),
  val descriptions: List<Description>? = emptyList(),
) : NamedModel

/**
 * Item categories determine where items will be placed in the players bag. See:
 * https://pokeapi.co/docs/v2#item-categories
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param items A list of items that are a part of this category.
 * @param names The name of this resource listed in different languages.
 * @param pocket The pocket items in this category are put into.
 */
@Serializable
public data class ItemCategory(
  override val id: Int? = null,
  override val name: String? = null,
  val items: List<NamedAPIResource>? = emptyList(), // Item
  val names: List<Name>? = emptyList(),
  val pocket: NamedAPIResource? = null, // ItemPocket
) : NamedModel

/**
 * The various effects of the move "Fling" when used with different items. See:
 * https://pokeapi.co/docs/v2#item-fling-effects
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param effectEntries The result of this fling effect listed in different languages.
 * @param items A list of items that have this fling effect.
 */
@Serializable
public data class ItemFlingEffect(
  override val id: Int? = null,
  override val name: String? = null,
  val effectEntries: List<Effect>? = emptyList(),
  val items: List<NamedAPIResource>? = emptyList(), // Item
) : NamedModel

/**
 * Pockets within the players bag used for storing items by category. See:
 * https://pokeapi.co/docs/v2#item-pockets
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param categories A list of item categories that are relevant to this item pocket.
 * @param names The name of this resource listed in different languages.
 */
@Serializable
public data class ItemPocket(
  override val id: Int? = null,
  override val name: String? = null,
  val categories: List<NamedAPIResource>? = emptyList(), // ItemCategory
  val names: List<Name>? = emptyList(),
) : NamedModel
