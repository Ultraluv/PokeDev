package com.ultraluv.pokedev.room.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "berry")
data class Berry(
    @PrimaryKey val id: Int? = null,
    @ColumnInfo(name = "name") val name: String? = null,
    @ColumnInfo(name = "growthTime") val growthTime: Int? = null,
    @ColumnInfo(name = "maxHarvest") val maxHarvest: Int? = null,
    @ColumnInfo(name = "naturalGiftPower") val naturalGiftPower: Int? = null,
    @ColumnInfo(name = "size") val size: Int? = null,
    @ColumnInfo(name = "smoothness") val smoothness: Int? = null,
    @ColumnInfo(name = "soilDryness") val soilDryness: Int? = null,
    // Todo Converters
    @ColumnInfo(name = "firmness") val firmness: NamedAPIResource? = null, // BerryFirmness
    // Todo Converters
    @ColumnInfo(name = "flavors") val flavors: List<BerryFlavorMap>? = emptyList(),
    // Todo Converters
    @ColumnInfo(name = "item") val item: NamedAPIResource? = null, // Item
    // Todo Converters
    @ColumnInfo(name = "naturalGiftType") val naturalGiftType: NamedAPIResource? = null, // Type
)

data class BerryFlavorMap(
    val potency: Int? = null,
    val flavor: NamedAPIResource? = null, // BerryFlavor
)