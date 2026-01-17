package com.ultraluv.pokedev.network.model

import kotlinx.serialization.Serializable

/**
 * Berries are small fruits that can provide HP and status condition restoration, stat enhancement,
 * and even damage negation when eaten by Pokémon. See: https://pokeapi.co/docs/v2#berries
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param growthTime Time it takes the tree to grow one stage, in hours. Berry trees go through four
 *   of these growth stages before they can be picked.
 * @param maxHarvest The maximum number of these berries that can grow on one tree in Generation IV.
 * @param naturalGiftPower The power of the move "Natural Gift" when used with this Berry.
 * @param size The size of this Berry, in millimeters.
 * @param smoothness The smoothness of this Berry, used in making Pokéblocks or Poffins.
 * @param soilDryness The speed at which this Berry dries out the soil as it grows. A higher rate
 *   means the soil dries more quickly.
 * @param firmness The firmness of this berry, used in making Pokéblocks or Poffins.
 * @param flavors A list of references to each flavor a berry can have and the potency of each of
 *   those flavors in regard to this berry.
 * @param item Berries are actually items. This is a reference to the item specific data for this
 *   berry.
 * @param naturalGiftType The type inherited by "Natural Gift" when used with this Berry.
 *
 *  * @param id 该资源的唯一标识符。
 *  * @param name 该资源的名称。
 *  * @param growthTime 树果每个阶段的生长时间（以小时为单位）。树果树会经历四个生长阶段，之后才能采摘。
 *  * @param maxHarvest 在第四世代中，一棵树上能结出的该树果的最大数量。
 *  * @param naturalGiftPower 当该树果用于招式“自然之力（Natural Gift）”时的威力。
 *  * @param size 该树果的大小（以毫米为单位）。
 *  * @param smoothness 该树果的柔软度，用于制作宝可方块或宝芬。
 *  * @param soilDryness 树果在生长过程中使土壤干燥的速度。数值越高，土壤干得越快。
 *  * @param firmness 树果的硬度，用于制作宝可方块或宝芬。
 *  * @param flavors 树果可能具有的各种味道及其对应的强度列表。
 *  * @param item 树果在游戏中本质上是一个道具。这里引用了该树果对应的道具数据。
 *  * @param naturalGiftType 当该树果用于招式“自然之力（Natural Gift）”时所继承的属性。
 *
 */
@Serializable
public data class Berry(
  override val id: Int? = null,
  override val name: String? = null,
  val growthTime: Int? = null,
  val maxHarvest: Int? = null,
  val naturalGiftPower: Int? = null,
  val size: Int? = null,
  val smoothness: Int? = null,
  val soilDryness: Int? = null,
  val firmness: NamedAPIResource? = null, // BerryFirmness
  val flavors: List<BerryFlavorMap>? = emptyList(),
  val item: NamedAPIResource? = null, // Item
  val naturalGiftType: NamedAPIResource? = null, // Type
) : NamedModel

/**
 * A flavor-to-potency mapping for a berry. See: https://pokeapi.co/docs/v2#berryflavormap
 *
 * @param potency How powerful the referenced flavor is for this berry.
 * @param flavor The referenced berry flavor.
 */
@Serializable
public data class BerryFlavorMap(
  val potency: Int? = null,
  val flavor: NamedAPIResource? = null, // BerryFlavor
)

/**
 * The firmness of berries, used in making Pokéblocks or Poffins. See:
 * https://pokeapi.co/docs/v2#berry-firmness
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param berries A list of the berries with this firmness.
 * @param names The name of this resource listed in different languages.
 */
@Serializable
public data class BerryFirmness(
  override val id: Int? = null,
  override val name: String? = null,
  val berries: List<NamedAPIResource>? = emptyList(), // Berry
  val names: List<Name>? = emptyList(),
) : NamedModel

/**
 * Flavors determine whether a Pokémon will benefit or suffer from eating a berry based on their
 * nature. See: https://pokeapi.co/docs/v2#berry-flavors
 *
 * @param id The identifier for this resource.
 * @param name The name for this resource.
 * @param berries A list of the berries with this flavor.
 * @param contestType The contest type that correlates with this berry flavor.
 * @param names The name of this resource listed in different languages.
 */
@Serializable
public data class BerryFlavor(
  override val id: Int? = null,
  override val name: String? = null,
  val berries: List<FlavorBerryMap>? = emptyList(),
  val contestType: NamedAPIResource? = null, // ContestType
  val names: List<Name>? = emptyList(),
) : NamedModel

/**
 * A berry-to-potency mapping for a flavor. See: https://pokeapi.co/docs/v2#flavorberrymap
 *
 * @param potency How powerful the referenced berry is for this flavor.
 * @param berry The referenced berry.
 */
@Serializable
public data class FlavorBerryMap(
  val potency: Int? = null,
  val berry: NamedAPIResource? = null, // Berry
)
