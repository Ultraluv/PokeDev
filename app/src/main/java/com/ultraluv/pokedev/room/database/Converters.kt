package com.ultraluv.pokedev.room.database

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.ultraluv.pokedev.room.entity.APIResource
import com.ultraluv.pokedev.room.entity.AbilityEffectChange
import com.ultraluv.pokedev.room.entity.AbilityFlavorText
import com.ultraluv.pokedev.room.entity.AbilityPokemon
import com.ultraluv.pokedev.room.entity.BerryFlavorMap
import com.ultraluv.pokedev.room.entity.PokemonCries
import com.ultraluv.pokedev.room.entity.BlackWhiteSprites
import com.ultraluv.pokedev.room.entity.ChainLink
import com.ultraluv.pokedev.room.entity.ContestComboSets
import com.ultraluv.pokedev.room.entity.Description
import com.ultraluv.pokedev.room.entity.Effect
import com.ultraluv.pokedev.room.entity.EvolutionDetail
import com.ultraluv.pokedev.room.entity.GameSprites
import com.ultraluv.pokedev.room.entity.GenerationGameIndex
import com.ultraluv.pokedev.room.entity.GenerationIGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIiiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIvGameSprites
import com.ultraluv.pokedev.room.entity.GenerationVGameSprites
import com.ultraluv.pokedev.room.entity.GenerationViGameSprites
import com.ultraluv.pokedev.room.entity.GenerationViiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationViiiGameSprites
import com.ultraluv.pokedev.room.entity.Genus
import com.ultraluv.pokedev.room.entity.ItemHolderPokemon
import com.ultraluv.pokedev.room.entity.ItemSprites
import com.ultraluv.pokedev.room.entity.MachineVersionDetail
import com.ultraluv.pokedev.room.entity.MoveFlavorText
import com.ultraluv.pokedev.room.entity.MoveMetaData
import com.ultraluv.pokedev.room.entity.MoveStatChange
import com.ultraluv.pokedev.room.entity.Name
import com.ultraluv.pokedev.room.entity.NamedAPIResource
import com.ultraluv.pokedev.room.entity.OtherGameSprites
import com.ultraluv.pokedev.room.entity.PalParkEncounterArea
import com.ultraluv.pokedev.room.entity.PastMoveStatValues
import com.ultraluv.pokedev.room.entity.PokemonAbility
import com.ultraluv.pokedev.room.entity.PokemonHeldItem
import com.ultraluv.pokedev.room.entity.PokemonMove
import com.ultraluv.pokedev.room.entity.PokemonMoveVersion
import com.ultraluv.pokedev.room.entity.PokemonPastAbility
import com.ultraluv.pokedev.room.entity.PokemonPastType
import com.ultraluv.pokedev.room.entity.PokemonSpeciesDexEntry
import com.ultraluv.pokedev.room.entity.PokemonSpeciesFlavorText
import com.ultraluv.pokedev.room.entity.PokemonSpeciesVariety
import com.ultraluv.pokedev.room.entity.PokemonSprites
import com.ultraluv.pokedev.room.entity.PokemonStat
import com.ultraluv.pokedev.room.entity.PokemonType
import com.ultraluv.pokedev.room.entity.VerboseEffect
import com.ultraluv.pokedev.room.entity.VersionGameIndex
import com.ultraluv.pokedev.room.entity.VersionGameSprites
import com.ultraluv.pokedev.room.entity.VersionGroupFlavorText

class Converters {
    val gson = Gson()

    // -------------------- Todo PokemonVariety Entity --------------------
    // -------------------- Todo NamedAPIResource --------------------
    @TypeConverter
    fun fromNamedAPIResource(value: NamedAPIResource?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toNamedAPIResource(value: String?): NamedAPIResource? =
        value?.let { gson.fromJson(it, NamedAPIResource::class.java) }

    // -------------------- Todo List<NamedAPIResource> --------------------
    @TypeConverter
    fun fromNamedAPIResourceList(value: List<NamedAPIResource>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toNamedAPIResourceList(value: String?): List<NamedAPIResource>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<NamedAPIResource>>() {}.type)
        }

    // -------------------- Todo PokemonAbility --------------------
    @TypeConverter
    fun fromPokemonAbility(value: PokemonAbility?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonAbility(value: String?): PokemonAbility? =
        value?.let { gson.fromJson(it, PokemonAbility::class.java) }

    // -------------------- Todo List<PokemonAbility> --------------------
    @TypeConverter
    fun fromPokemonAbilityList(value: List<PokemonAbility>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonAbilityList(value: String?): List<PokemonAbility>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonAbility>>() {}.type)
        }

    // -------------------- Todo VersionGameIndex --------------------
    @TypeConverter
    fun fromVersionGameIndex(value: VersionGameIndex?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVersionGameIndex(value: String?): VersionGameIndex? =
        value?.let { gson.fromJson(it, VersionGameIndex::class.java) }

    // -------------------- Todo List<VersionGameIndex> --------------------
    @TypeConverter
    fun fromVersionGameIndexList(value: List<VersionGameIndex>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVersionGameIndexList(value: String?): List<VersionGameIndex>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<VersionGameIndex>>() {}.type)
        }

    // -------------------- Todo PokemonHeldItem --------------------
    @TypeConverter
    fun fromPokemonHeldItem(value: PokemonHeldItem?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonHeldItem(value: String?): PokemonHeldItem? =
        value?.let { gson.fromJson(it, PokemonHeldItem::class.java) }

    // -------------------- Todo List<PokemonHeldItem> --------------------
    @TypeConverter
    fun fromPokemonHeldItemList(value: List<PokemonHeldItem>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonHeldItemList(value: String?): List<PokemonHeldItem>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonHeldItem>>() {}.type)
        }

    // -------------------- Todo PokemonMove --------------------
    @TypeConverter
    fun fromPokemonMove(value: PokemonMove?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonMove(value: String?): PokemonMove? =
        value?.let { gson.fromJson(it, PokemonMove::class.java) }

    // -------------------- Todo List<PokemonMove> --------------------
    @TypeConverter
    fun fromPokemonMoveList(value: List<PokemonMove>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonMoveList(value: String?): List<PokemonMove>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonMove>>() {}.type)
        }

    // -------------------- Todo PokemonMoveVersion --------------------
    @TypeConverter
    fun fromPokemonMoveVersion(value: PokemonMoveVersion?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonMoveVersion(value: String?): PokemonMoveVersion? =
        value?.let { gson.fromJson(it, PokemonMoveVersion::class.java) }

    // -------------------- Todo List<PokemonMoveVersion> --------------------
    @TypeConverter
    fun fromPokemonMoveVersionList(value: List<PokemonMoveVersion>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonMoveVersionList(value: String?): List<PokemonMoveVersion>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonMoveVersion>>() {}.type)
        }

    // -------------------- Todo PokemonStat --------------------
    @TypeConverter
    fun fromPokemonStat(value: PokemonStat?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonStat(value: String?): PokemonStat? =
        value?.let { gson.fromJson(it, PokemonStat::class.java) }

    // -------------------- Todo List<PokemonStat> --------------------
    @TypeConverter
    fun fromPokemonStatList(value: List<PokemonStat>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonStatList(value: String?): List<PokemonStat>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonStat>>() {}.type)
        }

    // -------------------- Todo PokemonType --------------------
    @TypeConverter
    fun fromPokemonType(value: PokemonType?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonType(value: String?): PokemonType? =
        value?.let { gson.fromJson(it, PokemonType::class.java) }

    // -------------------- Todo List<PokemonType> --------------------
    @TypeConverter
    fun fromPokemonTypeList(value: List<PokemonType>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonTypeList(value: String?): List<PokemonType>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonType>>() {}.type)
        }
    // -------------------- Todo PokemonPastType --------------------
    @TypeConverter
    fun fromPokemonPastType(value: PokemonPastType?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonPastType(value: String?): PokemonPastType? =
        value?.let { gson.fromJson(it, PokemonPastType::class.java) }

    // -------------------- Todo List<PokemonPastType> --------------------
    @TypeConverter
    fun fromPokemonPastTypeList(value: List<PokemonPastType>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonPastTypeList(value: String?): List<PokemonPastType>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonPastType>>() {}.type)
        }

    // -------------------- Todo PokemonPastAbility --------------------
    @TypeConverter
    fun fromPokemonPastAbility(value: PokemonPastAbility?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonPastAbility(value: String?): PokemonPastAbility? =
        value?.let { gson.fromJson(it, PokemonPastAbility::class.java) }

    // -------------------- Todo List<PokemonPastAbility> --------------------
    @TypeConverter
    fun fromPokemonPastAbilityList(value: List<PokemonPastAbility>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonPastAbilityList(value: String?): List<PokemonPastAbility>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonPastAbility>>() {}.type)
        }

    // -------------------- Todo PokemonCries --------------------
    @TypeConverter
    fun fromPokemonCries(value: PokemonCries?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonCries(value: String?): PokemonCries? =
        value?.let { gson.fromJson(it, PokemonCries::class.java)}

    // -------------------- Todo List<PokemonCries> --------------------
    @TypeConverter
    fun fromPokemonCriesList(value: List<PokemonCries>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonCriesList(value: String?): List<PokemonCries>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonCries>>() {}.type)
        }

    // -------------------- Todo PokemonSprites --------------------
    @TypeConverter
    fun fromPokemonSprites(value: PokemonSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSprites(value: String?): PokemonSprites? =
        value?.let { gson.fromJson(it, PokemonSprites::class.java)}

    // -------------------- Todo List<PokemonSprites> --------------------
    @TypeConverter
    fun fromPokemonSpritesList(value: List<PokemonSprites>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpritesList(value: String?): List<PokemonSprites>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonSprites>>() {}.type)
        }

    // -------------------- Todo OtherGameSprites --------------------
    @TypeConverter
    fun fromOtherGameSprites(value: OtherGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toOtherGameSprites(value: String?): OtherGameSprites? =
        value?.let { gson.fromJson(it, OtherGameSprites::class.java)}

    // -------------------- Todo List<OtherGameSprites> --------------------
    @TypeConverter
    fun fromOtherGameSpritesList(value: List<OtherGameSprites>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toOtherGameSpritesList(value: String?): List<OtherGameSprites>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<OtherGameSprites>>() {}.type)
        }

    // -------------------- Todo VersionGameSprites --------------------
    @TypeConverter
    fun fromVersionGameSprites(value: VersionGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVersionGameSprites(value: String?): VersionGameSprites? =
        value?.let { gson.fromJson(it, VersionGameSprites::class.java)}

    // -------------------- Todo List<VersionGameSprites> --------------------
    @TypeConverter
    fun fromVersionGameSpritesList(value: List<VersionGameSprites>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVersionGameSpritesList(value: String?): List<VersionGameSprites>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<VersionGameSprites>>() {}.type)
        }

    // -------------------- Todo GameSprites --------------------
    @TypeConverter
    fun fromGameSprites(value: GameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGameSprites(value: String?): GameSprites? =
        value?.let { gson.fromJson(it, GameSprites::class.java)}

    // -------------------- Todo List<GameSprites> --------------------
    @TypeConverter
    fun fromGameSpritesList(value: List<GameSprites>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGameSpritesList(value: String?): List<GameSprites>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<GameSprites>>() {}.type)
        }

    // -------------------- Todo GenerationIGameSprites --------------------
    @TypeConverter
    fun fromGenerationIGameSprites(value: GenerationIGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationIGameSprites(value: String?): GenerationIGameSprites? =
        value?.let { gson.fromJson(it, GenerationIGameSprites::class.java)}

    // -------------------- Todo GenerationIiGameSprites --------------------
    @TypeConverter
    fun fromGenerationIiGameSprites(value: GenerationIiGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationIiGameSprites(value: String?): GenerationIiGameSprites? =
        value?.let { gson.fromJson(it, GenerationIiGameSprites::class.java)}

    // -------------------- Todo GenerationIiiGameSprites --------------------
    @TypeConverter
    fun fromGenerationIiiGameSprites(value: GenerationIiiGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationIiiGameSprites(value: String?): GenerationIiiGameSprites? =
        value?.let { gson.fromJson(it, GenerationIiiGameSprites::class.java)}

    // -------------------- Todo GenerationIvGameSprites --------------------
    @TypeConverter
    fun fromGenerationIvGameSprites(value: GenerationIvGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationIvGameSprites(value: String?): GenerationIvGameSprites? =
        value?.let { gson.fromJson(it, GenerationIvGameSprites::class.java)}

    // -------------------- Todo GenerationVGameSprites --------------------
    @TypeConverter
    fun fromGenerationVGameSprites(value: GenerationVGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationVGameSprites(value: String?): GenerationVGameSprites? =
        value?.let { gson.fromJson(it, GenerationVGameSprites::class.java)}

    // -------------------- Todo GenerationViGameSprites --------------------
    @TypeConverter
    fun fromGenerationViGameSprites(value: GenerationViGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationViGameSprites(value: String?): GenerationViGameSprites? =
        value?.let { gson.fromJson(it, GenerationViGameSprites::class.java)}

    // -------------------- Todo GenerationViiGameSprites --------------------
    @TypeConverter
    fun fromGenerationViiGameSprites(value: GenerationViiGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationViiGameSprites(value: String?): GenerationViiGameSprites? =
        value?.let { gson.fromJson(it, GenerationViiGameSprites::class.java)}

    // -------------------- Todo GenerationViiiGameSprites --------------------
    @TypeConverter
    fun fromGenerationViiiGameSprites(value: GenerationViiiGameSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationViiiGameSprites(value: String?): GenerationViiiGameSprites? =
        value?.let { gson.fromJson(it, GenerationViiiGameSprites::class.java)}

    // -------------------- Todo BlackWhiteSprites --------------------
    @TypeConverter
    fun fromBlackWhiteSprites(value: BlackWhiteSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toBlackWhiteSprites(value: String?): BlackWhiteSprites? =
        value?.let { gson.fromJson(it, BlackWhiteSprites::class.java)}

    // -------------------- Todo PokemonSpecies Entity --------------------
    // -------------------- Todo PokemonSpeciesDexEntry --------------------
    @TypeConverter
    fun fromPokemonSpeciesDexEntry(value: PokemonSpeciesDexEntry?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpeciesDexEntry(value: String?): PokemonSpeciesDexEntry? =
        value?.let { gson.fromJson(it, PokemonSpeciesDexEntry::class.java)}

    // -------------------- Todo List<PokemonSpeciesDexEntry> --------------------
    @TypeConverter
    fun fromPokemonSpeciesDexEntryList(value: List<PokemonSpeciesDexEntry>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpeciesDexEntryList(value: String?): List<PokemonSpeciesDexEntry>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonSpeciesDexEntry>>() {}.type)
        }

    // -------------------- Todo APIResource --------------------
    @TypeConverter
    fun fromAPIResource(value: APIResource?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAPIResource(value: String?): APIResource? =
        value?.let { gson.fromJson(it, APIResource::class.java)}

    // -------------------- Todo List<APIResource> --------------------
    @TypeConverter
    fun fromAPIResourceList(value: List<APIResource>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAPIResourceList(value: String?): List<APIResource>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<APIResource>>() {}.type)
        }

    // -------------------- Todo Name --------------------
    @TypeConverter
    fun fromName(value: Name?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toName(value: String?): Name? =
        value?.let { gson.fromJson(it, Name::class.java)}

    // -------------------- Todo List<Name> --------------------
    @TypeConverter
    fun fromNameList(value: List<Name>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toNameList(value: String?): List<Name>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<Name>>() {}.type)
        }

    // -------------------- Todo PalParkEncounterArea --------------------
    @TypeConverter
    fun fromPalParkEncounterArea(value: PalParkEncounterArea?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPalParkEncounterArea(value: String?): PalParkEncounterArea? =
        value?.let { gson.fromJson(it, PalParkEncounterArea::class.java)}

    // -------------------- Todo List<PalParkEncounterArea> --------------------
    @TypeConverter
    fun fromPalParkEncounterAreaList(value: List<PalParkEncounterArea>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPalParkEncounterAreaList(value: String?): List<PalParkEncounterArea>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PalParkEncounterArea>>() {}.type)
        }

    // -------------------- Todo Description --------------------
    @TypeConverter
    fun fromDescription(value: Description?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toDescription(value: String?): Description? =
        value?.let { gson.fromJson(it, Description::class.java)}

    // -------------------- Todo List<Description> --------------------
    @TypeConverter
    fun fromDescriptionList(value: List<Description>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toDescriptionList(value: String?): List<Description>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<Description>>() {}.type)
        }

    // -------------------- Todo Genus --------------------
    @TypeConverter
    fun fromGenus(value: Genus?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenus(value: String?): Genus? =
        value?.let { gson.fromJson(it, Genus::class.java)}

    // -------------------- Todo List<Genus> --------------------
    @TypeConverter
    fun fromGenusList(value: List<Genus>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenusList(value: String?): List<Genus>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<Genus>>() {}.type)
        }

    // -------------------- Todo PokemonSpeciesVariety --------------------
    @TypeConverter
    fun fromPokemonSpeciesVariety(value: PokemonSpeciesVariety?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpeciesVariety(value: String?): PokemonSpeciesVariety? =
        value?.let { gson.fromJson(it, PokemonSpeciesVariety::class.java)}

    // -------------------- Todo List<PokemonSpeciesVariety> --------------------
    @TypeConverter
    fun fromPokemonSpeciesVarietyList(value: List<PokemonSpeciesVariety>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpeciesVarietyList(value: String?): List<PokemonSpeciesVariety>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonSpeciesVariety>>() {}.type)
        }

    // -------------------- Todo PokemonSpeciesFlavorText --------------------
    @TypeConverter
    fun fromPokemonSpeciesFlavorText(value: PokemonSpeciesFlavorText?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpeciesFlavorText(value: String?): PokemonSpeciesFlavorText? =
        value?.let { gson.fromJson(it, PokemonSpeciesFlavorText::class.java)}

    // -------------------- Todo List<PokemonSpeciesFlavorText> --------------------
    @TypeConverter
    fun fromPokemonSpeciesFlavorTextList(value: List<PokemonSpeciesFlavorText>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPokemonSpeciesFlavorTextList(value: String?): List<PokemonSpeciesFlavorText>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PokemonSpeciesFlavorText>>() {}.type)
        }

    // -------------------- Todo Berry Entity --------------------
    // -------------------- Todo BerryFlavorMap --------------------
    @TypeConverter
    fun fromBerryFlavorMap(value: BerryFlavorMap?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toBerryFlavorMap(value: String?): BerryFlavorMap? =
        value?.let { gson.fromJson(it, BerryFlavorMap::class.java)}

    // -------------------- Todo List<BerryFlavorMap> --------------------
    @TypeConverter
    fun fromBerryFlavorMapList(value: List<BerryFlavorMap>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toBerryFlavorMapList(value: String?): List<BerryFlavorMap>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<BerryFlavorMap>>() {}.type)
        }

    // -------------------- Todo Item Entity --------------------
    // -------------------- Todo VerboseEffect --------------------
    @TypeConverter
    fun fromVerboseEffect(value: VerboseEffect?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVerboseEffect(value: String?): VerboseEffect? =
        value?.let { gson.fromJson(it, VerboseEffect::class.java)}

    // -------------------- Todo List<VerboseEffect> --------------------
    @TypeConverter
    fun fromVerboseEffectList(value: List<VerboseEffect>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVerboseEffectList(value: String?): List<VerboseEffect>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<VerboseEffect>>() {}.type)
        }

    // -------------------- Todo VersionGroupFlavorText --------------------
    @TypeConverter
    fun fromVersionGroupFlavorText(value: VersionGroupFlavorText?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVersionGroupFlavorText(value: String?): VersionGroupFlavorText? =
        value?.let { gson.fromJson(it, VersionGroupFlavorText::class.java)}

    // -------------------- Todo List<VersionGroupFlavorText> --------------------
    @TypeConverter
    fun fromVersionGroupFlavorTextList(value: List<VersionGroupFlavorText>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toVersionGroupFlavorTextList(value: String?): List<VersionGroupFlavorText>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<VersionGroupFlavorText>>() {}.type)
        }

    // -------------------- Todo GenerationGameIndex --------------------
    @TypeConverter
    fun fromGenerationGameIndex(value: GenerationGameIndex?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationGameIndex(value: String?): GenerationGameIndex? =
        value?.let { gson.fromJson(it, GenerationGameIndex::class.java)}

    // -------------------- Todo List<GenerationGameIndex> --------------------
    @TypeConverter
    fun fromGenerationGameIndexList(value: List<GenerationGameIndex>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toGenerationGameIndexList(value: String?): List<GenerationGameIndex>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<GenerationGameIndex>>() {}.type)
        }

    // -------------------- Todo ItemHolderPokemon --------------------
    @TypeConverter
    fun fromItemHolderPokemon(value: ItemHolderPokemon?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toItemHolderPokemon(value: String?): ItemHolderPokemon? =
        value?.let { gson.fromJson(it, ItemHolderPokemon::class.java)}

    // -------------------- Todo List<ItemHolderPokemon> --------------------
    @TypeConverter
    fun fromItemHolderPokemonList(value: List<ItemHolderPokemon>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toItemHolderPokemonList(value: String?): List<ItemHolderPokemon>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<ItemHolderPokemon>>() {}.type)
        }

    // -------------------- Todo ItemSprites --------------------
    @TypeConverter
    fun fromItemSprites(value: ItemSprites?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toItemSprites(value: String?): ItemSprites? =
        value?.let { gson.fromJson(it, ItemSprites::class.java)}

    // -------------------- Todo List<ItemSprites> --------------------
    @TypeConverter
    fun fromItemSpritesList(value: List<ItemSprites>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toItemSpritesList(value: String?): List<ItemSprites>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<ItemSprites>>() {}.type)
        }

    // -------------------- Todo MachineVersionDetail --------------------
    @TypeConverter
    fun fromMachineVersionDetail(value: MachineVersionDetail?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMachineVersionDetail(value: String?): MachineVersionDetail? =
        value?.let { gson.fromJson(it, MachineVersionDetail::class.java)}

    // -------------------- Todo List<MachineVersionDetail> --------------------
    @TypeConverter
    fun fromMachineVersionDetailList(value: List<MachineVersionDetail>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMachineVersionDetailList(value: String?): List<MachineVersionDetail>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<MachineVersionDetail>>() {}.type)
        }

    // -------------------- Todo Move Entity --------------------
    // -------------------- Todo ContestComboSets --------------------
    @TypeConverter
    fun fromContestComboSets(value: ContestComboSets?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toContestComboSets(value: String?): ContestComboSets? =
        value?.let { gson.fromJson(it, ContestComboSets::class.java)}

    // -------------------- Todo List<ContestComboSets> --------------------
    @TypeConverter
    fun fromContestComboSetsList(value: List<ContestComboSets>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toContestComboSetsList(value: String?): List<ContestComboSets>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<ContestComboSets>>() {}.type)
        }

    // -------------------- Todo AbilityEffectChange --------------------
    @TypeConverter
    fun fromAbilityEffectChange(value: AbilityEffectChange?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAbilityEffectChange(value: String?): AbilityEffectChange? =
        value?.let { gson.fromJson(it, AbilityEffectChange::class.java)}

    // -------------------- Todo List<AbilityEffectChange> --------------------
    @TypeConverter
    fun fromAbilityEffectChangeList(value: List<AbilityEffectChange>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAbilityEffectChangeList(value: String?): List<AbilityEffectChange>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<AbilityEffectChange>>() {}.type)
        }

    // -------------------- Todo Effect --------------------
    @TypeConverter
    fun fromEffect(value: Effect?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toEffect(value: String?): Effect? =
        value?.let { gson.fromJson(it, Effect::class.java)}

    // -------------------- Todo List<Effect> --------------------
    @TypeConverter
    fun fromEffectList(value: List<Effect>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toEffectList(value: String?): List<Effect>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<Effect>>() {}.type)
        }

    // -------------------- Todo MoveMetaData --------------------
    @TypeConverter
    fun fromMoveMetaData(value: MoveMetaData?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMoveMetaData(value: String?): MoveMetaData? =
        value?.let { gson.fromJson(it, MoveMetaData::class.java)}

    // -------------------- Todo List<MoveMetaData> --------------------
    @TypeConverter
    fun fromMoveMetaDataList(value: List<MoveMetaData>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMoveMetaDataList(value: String?): List<MoveMetaData>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<MoveMetaData>>() {}.type)
        }

    // -------------------- Todo PastMoveStatValues --------------------
    @TypeConverter
    fun fromPastMoveStatValues(value: PastMoveStatValues?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPastMoveStatValues(value: String?): PastMoveStatValues? =
        value?.let { gson.fromJson(it, PastMoveStatValues::class.java)}

    // -------------------- Todo List<PastMoveStatValues> --------------------
    @TypeConverter
    fun fromPastMoveStatValuesList(value: List<PastMoveStatValues>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toPastMoveStatValuesList(value: String?): List<PastMoveStatValues>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<PastMoveStatValues>>() {}.type)
        }

    // -------------------- Todo MoveStatChange --------------------
    @TypeConverter
    fun fromMoveStatChange(value: MoveStatChange?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMoveStatChange(value: String?): MoveStatChange? =
        value?.let { gson.fromJson(it, MoveStatChange::class.java)}

    // -------------------- Todo List<MoveStatChange> --------------------
    @TypeConverter
    fun fromMoveStatChangeList(value: List<MoveStatChange>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMoveStatChangeList(value: String?): List<MoveStatChange>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<MoveStatChange>>() {}.type)
        }

    // -------------------- Todo MoveFlavorText --------------------
    @TypeConverter
    fun fromMoveFlavorText(value: MoveFlavorText?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMoveFlavorText(value: String?): MoveFlavorText? =
        value?.let { gson.fromJson(it, MoveFlavorText::class.java)}

    // -------------------- Todo List<MoveFlavorText> --------------------
    @TypeConverter
    fun fromMoveFlavorTextList(value: List<MoveFlavorText>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toMoveFlavorTextList(value: String?): List<MoveFlavorText>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<MoveFlavorText>>() {}.type)
        }

    // -------------------- Todo Ability Entity --------------------
    // -------------------- Todo AbilityFlavorText --------------------
    @TypeConverter
    fun fromAbilityFlavorText(value: AbilityFlavorText?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAbilityFlavorText(value: String?): AbilityFlavorText? =
        value?.let { gson.fromJson(it, AbilityFlavorText::class.java)}

    // -------------------- Todo List<AbilityFlavorText> --------------------
    @TypeConverter
    fun fromAbilityFlavorTextList(value: List<AbilityFlavorText>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAbilityFlavorTextList(value: String?): List<AbilityFlavorText>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<AbilityFlavorText>>() {}.type)
        }

    // -------------------- Todo AbilityPokemon --------------------
    @TypeConverter
    fun fromAbilityPokemon(value: AbilityPokemon?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAbilityPokemon(value: String?): AbilityPokemon? =
        value?.let { gson.fromJson(it, AbilityPokemon::class.java)}

    // -------------------- Todo List<AbilityPokemon> --------------------
    @TypeConverter
    fun fromAbilityPokemonList(value: List<AbilityPokemon>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toAbilityPokemonList(value: String?): List<AbilityPokemon>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<AbilityPokemon>>() {}.type)
        }

    // -------------------- Todo EvolutionChain Entity --------------------
    // -------------------- Todo ChainLink --------------------
    @TypeConverter
    fun fromChainLink(value: ChainLink?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toChainLink(value: String?): ChainLink? =
        value?.let { gson.fromJson(it, ChainLink::class.java)}

    // -------------------- Todo List<ChainLink> --------------------
    @TypeConverter
    fun fromChainLinkList(value: List<ChainLink>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toChainLinkList(value: String?): List<ChainLink>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<ChainLink>>() {}.type)
        }

    // -------------------- Todo EvolutionDetail --------------------
    @TypeConverter
    fun fromEvolutionDetail(value: EvolutionDetail?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toEvolutionDetail(value: String?): EvolutionDetail? =
        value?.let { gson.fromJson(it, EvolutionDetail::class.java)}

    // -------------------- Todo List<EvolutionDetail> --------------------
    @TypeConverter
    fun fromEvolutionDetailList(value: List<EvolutionDetail>?): String? =
        gson.toJson(value)

    @TypeConverter
    fun toEvolutionDetailList(value: String?): List<EvolutionDetail>? =
        value?.let {
            gson.fromJson(it, object : TypeToken<List<EvolutionDetail>>() {}.type)
        }

    // -------------------- Todo EvolutionChain Entity --------------------
    // -------------------- Todo ChainLink --------------------
}
