package com.ultraluv.pokedev.mapper

// PokemonVariety
import com.ultraluv.pokedev.network.model.NamedAPIResource as NetworkNamedAPIResource
import com.ultraluv.pokedev.room.entity.NamedAPIResource as EntityNamedAPIResource
import com.ultraluv.pokedev.network.model.PokemonVariety as NetworkPokemonVariety
import com.ultraluv.pokedev.room.entity.PokemonVariety as EntityPokemonVariety
import com.ultraluv.pokedev.network.model.PokemonAbility as NetworkPokemonAbility
import com.ultraluv.pokedev.room.entity.PokemonAbility as EntityPokemonAbility
import com.ultraluv.pokedev.network.model.VersionGameIndex as NetworkVersionGameIndex
import com.ultraluv.pokedev.room.entity.VersionGameIndex as EntityVersionGameIndex
import com.ultraluv.pokedev.network.model.PokemonHeldItem as NetworkPokemonHeldItem
import com.ultraluv.pokedev.room.entity.PokemonHeldItem as EntityPokemonHeldItem
import com.ultraluv.pokedev.network.model.PokemonHeldItemVersion as NetworkPokemonHeldItemVersion
import com.ultraluv.pokedev.room.entity.PokemonHeldItemVersion as EntityPokemonHeldItemVersion
import com.ultraluv.pokedev.network.model.PokemonMove as NetworkPokemonMove
import com.ultraluv.pokedev.room.entity.PokemonMove as EntityPokemonMove
import com.ultraluv.pokedev.network.model.PokemonMoveVersion as NetworkPokemonMoveVersion
import com.ultraluv.pokedev.room.entity.PokemonMoveVersion as EntityPokemonMoveVersion
import com.ultraluv.pokedev.network.model.PokemonStat as NetworkPokemonStat
import com.ultraluv.pokedev.room.entity.PokemonStat as EntityPokemonStat
import com.ultraluv.pokedev.network.model.PokemonType as NetworkPokemonType
import com.ultraluv.pokedev.room.entity.PokemonType as EntityPokemonType
import com.ultraluv.pokedev.network.model.PokemonPastType as NetworkPokemonPastType
import com.ultraluv.pokedev.room.entity.PokemonPastType as EntityPokemonPastType
import com.ultraluv.pokedev.network.model.PokemonPastAbility as NetworkPokemonPastAbility
import com.ultraluv.pokedev.room.entity.PokemonPastAbility as EntityPokemonPastAbility
import com.ultraluv.pokedev.network.model.PokemonCries as NetworkPokemonCries
import com.ultraluv.pokedev.room.entity.PokemonCries as EntityPokemonCries
import com.ultraluv.pokedev.network.model.PokemonSprites as NetworkPokemonSprites
import com.ultraluv.pokedev.room.entity.PokemonSprites as EntityPokemonSprites
import com.ultraluv.pokedev.network.model.OtherGameSprites as NetworkOtherGameSprites
import com.ultraluv.pokedev.room.entity.OtherGameSprites as EntityOtherGameSprites
import com.ultraluv.pokedev.network.model.GameSprites as NetworkGameSprites
import com.ultraluv.pokedev.room.entity.GameSprites as EntityGameSprites
import com.ultraluv.pokedev.network.model.VersionGameSprites as NetworkVersionGameSprites
import com.ultraluv.pokedev.room.entity.VersionGameSprites as EntityVersionGameSprites
import com.ultraluv.pokedev.network.model.GenerationIGameSprites as NetworkGenerationIGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIGameSprites as EntityGenerationIGameSprites
import com.ultraluv.pokedev.network.model.GenerationIiGameSprites as NetworkGenerationIiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIiGameSprites as EntityGenerationIiGameSprites
import com.ultraluv.pokedev.network.model.GenerationIiiGameSprites as NetworkGenerationIiiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIiiGameSprites as EntityGenerationIiiGameSprites
import com.ultraluv.pokedev.network.model.GenerationIvGameSprites as NetworkGenerationIvGameSprites
import com.ultraluv.pokedev.room.entity.GenerationIvGameSprites as EntityGenerationIvGameSprites
import com.ultraluv.pokedev.network.model.GenerationVGameSprites as NetworkGenerationVGameSprites
import com.ultraluv.pokedev.room.entity.GenerationVGameSprites as EntityGenerationVGameSprites
import com.ultraluv.pokedev.network.model.GenerationViGameSprites as NetworkGenerationViGameSprites
import com.ultraluv.pokedev.room.entity.GenerationViGameSprites as EntityGenerationViGameSprites
import com.ultraluv.pokedev.network.model.GenerationViiGameSprites as NetworkGenerationViiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationViiGameSprites as EntityGenerationViiGameSprites
import com.ultraluv.pokedev.network.model.GenerationViiiGameSprites as NetworkGenerationViiiGameSprites
import com.ultraluv.pokedev.room.entity.GenerationViiiGameSprites as EntityGenerationViiiGameSprites
import com.ultraluv.pokedev.network.model.BlackWhiteSprites as NetworkBlackWhiteSprites
import com.ultraluv.pokedev.room.entity.BlackWhiteSprites as EntityBlackWhiteSprites
// PokemonSpecies
import com.ultraluv.pokedev.network.model.PokemonSpecies as NetworkPokemonSpecies
import com.ultraluv.pokedev.room.entity.PokemonSpecies as EntityPokemonSpecies
import com.ultraluv.pokedev.network.model.PokemonSpeciesDexEntry as NetworkPokemonSpeciesDexEntry
import com.ultraluv.pokedev.room.entity.PokemonSpeciesDexEntry as EntityPokemonSpeciesDexEntry
import com.ultraluv.pokedev.network.model.APIResource as NetworkAPIResource
import com.ultraluv.pokedev.room.entity.APIResource as EntityAPIResource
import com.ultraluv.pokedev.network.model.Name as NetworkName
import com.ultraluv.pokedev.room.entity.Name as EntityName
import com.ultraluv.pokedev.network.model.PalParkEncounterArea as NetworkPalParkEncounterArea
import com.ultraluv.pokedev.room.entity.PalParkEncounterArea as EntityPalParkEncounterArea
import com.ultraluv.pokedev.network.model.Description as NetworkDescription
import com.ultraluv.pokedev.room.entity.Description as EntityDescription
import com.ultraluv.pokedev.network.model.Genus as NetworkGenus
import com.ultraluv.pokedev.room.entity.Genus as EntityGenus
import com.ultraluv.pokedev.network.model.PokemonSpeciesVariety as NetworkPokemonSpeciesVariety
import com.ultraluv.pokedev.room.entity.PokemonSpeciesVariety as EntityPokemonSpeciesVariety
import com.ultraluv.pokedev.network.model.PokemonSpeciesFlavorText as NetworkPokemonSpeciesFlavorText
import com.ultraluv.pokedev.room.entity.PokemonSpeciesFlavorText as EntityPokemonSpeciesFlavorText
// Berry
import com.ultraluv.pokedev.network.model.Berry as NetworkBerry
import com.ultraluv.pokedev.room.entity.Berry as EntityBerry
import com.ultraluv.pokedev.network.model.BerryFlavorMap as NetworkBerryFlavorMap
import com.ultraluv.pokedev.room.entity.BerryFlavorMap as EntityBerryFlavorMap
// Item
import com.ultraluv.pokedev.network.model.Item as NetworkItem
import com.ultraluv.pokedev.room.entity.Item as EntityItem
import com.ultraluv.pokedev.network.model.VerboseEffect as NetworkVerboseEffect
import com.ultraluv.pokedev.room.entity.VerboseEffect as EntityVerboseEffect
import com.ultraluv.pokedev.network.model.VersionGroupFlavorText as NetworkVersionGroupFlavorText
import com.ultraluv.pokedev.room.entity.VersionGroupFlavorText as EntityVersionGroupFlavorText
import com.ultraluv.pokedev.network.model.GenerationGameIndex as NetworkGenerationGameIndex
import com.ultraluv.pokedev.room.entity.GenerationGameIndex as EntityGenerationGameIndex
import com.ultraluv.pokedev.network.model.ItemHolderPokemon as NetworkItemHolderPokemon
import com.ultraluv.pokedev.room.entity.ItemHolderPokemon as EntityItemHolderPokemon
import com.ultraluv.pokedev.network.model.ItemHolderPokemonVersionDetail as NetworkItemHolderPokemonVersionDetail
import com.ultraluv.pokedev.room.entity.ItemHolderPokemonVersionDetail as EntityItemHolderPokemonVersionDetail
import com.ultraluv.pokedev.network.model.ItemSprites as NetworkItemSprites
import com.ultraluv.pokedev.room.entity.ItemSprites as EntityItemSprites
import com.ultraluv.pokedev.network.model.MachineVersionDetail as NetworkMachineVersionDetail
import com.ultraluv.pokedev.room.entity.MachineVersionDetail as EntityMachineVersionDetail
// Move
import com.ultraluv.pokedev.network.model.Move as NetworkMove
import com.ultraluv.pokedev.room.entity.Move as EntityMove
import com.ultraluv.pokedev.network.model.ContestComboSets as NetworkContestComboSets
import com.ultraluv.pokedev.room.entity.ContestComboSets as EntityContestComboSets
import com.ultraluv.pokedev.network.model.ContestComboDetail as NetworkContestComboDetail
import com.ultraluv.pokedev.room.entity.ContestComboDetail as EntityContestComboDetail
import com.ultraluv.pokedev.network.model.AbilityEffectChange as NetworkAbilityEffectChange
import com.ultraluv.pokedev.room.entity.AbilityEffectChange as EntityAbilityEffectChange
import com.ultraluv.pokedev.network.model.Effect as NetworkEffect
import com.ultraluv.pokedev.room.entity.Effect as EntityEffect
import com.ultraluv.pokedev.network.model.MoveMetaData as NetworkMoveMetaData
import com.ultraluv.pokedev.room.entity.MoveMetaData as EntityMoveMetaData
import com.ultraluv.pokedev.network.model.PastMoveStatValues as NetworkPastMoveStatValues
import com.ultraluv.pokedev.room.entity.PastMoveStatValues as EntityPastMoveStatValues
import com.ultraluv.pokedev.network.model.MoveStatChange as NetworkMoveStatChange
import com.ultraluv.pokedev.room.entity.MoveStatChange as EntityMoveStatChange
import com.ultraluv.pokedev.network.model.MoveFlavorText as NetworkMoveFlavorText
import com.ultraluv.pokedev.room.entity.MoveFlavorText as EntityMoveFlavorText
// VersionGroup
import com.ultraluv.pokedev.network.model.VersionGroup as NetworkVersionGroup
import com.ultraluv.pokedev.room.entity.VersionGroup as EntityVersionGroup
// Ability
import com.ultraluv.pokedev.network.model.Ability as NetworkAbility
import com.ultraluv.pokedev.room.entity.Ability as EntityAbility
import com.ultraluv.pokedev.network.model.AbilityFlavorText as NetworkAbilityFlavorText
import com.ultraluv.pokedev.room.entity.AbilityFlavorText as EntityAbilityFlavorText
import com.ultraluv.pokedev.network.model.AbilityPokemon as NetworkAbilityPokemon
import com.ultraluv.pokedev.room.entity.AbilityPokemon as EntityAbilityPokemon
// EvolutionChain
import com.ultraluv.pokedev.network.model.EvolutionChain as NetworkEvolutionChain
import com.ultraluv.pokedev.room.entity.EvolutionChain as EntityEvolutionChain
import com.ultraluv.pokedev.network.model.ChainLink as NetworkChainLink
import com.ultraluv.pokedev.room.entity.ChainLink as EntityChainLink
import com.ultraluv.pokedev.network.model.EvolutionDetail as NetworkEvolutionDetail
import com.ultraluv.pokedev.room.entity.EvolutionDetail as EntityEvolutionDetail
// Version
import com.ultraluv.pokedev.network.model.Version as NetworkVersion
import com.ultraluv.pokedev.room.entity.Version as EntityVersion
// Generation
import com.ultraluv.pokedev.network.model.Generation as NetworkGeneration
import com.ultraluv.pokedev.room.entity.Generation as EntityGeneration
// Todo


// Todo ---------- PokemonVariety toEntity ----------
fun NetworkPokemonVariety.toEntity(): EntityPokemonVariety {
    return EntityPokemonVariety(
        id = this.id,
        name = this.name,
        baseExperience = this.baseExperience,
        height = this.height,
        isDefault = this.isDefault,
        order = this.order,
        weight = this.weight,
        species = this.species?.toEntity(),
        abilities = this.abilities?.map{ it.toEntity() },
        forms = this.forms?.map{ it.toEntity() },
        gameIndices = this.gameIndices?.map{ it.toEntity() },
        heldItems = this.heldItems?.map { it.toEntity() },
        locationAreaEncounters = this.locationAreaEncounters,
        moves = this.moves?.map { it.toEntity() },
        stats = this.stats?.map { it.toEntity() },
        types = this.types?.map { it.toEntity() },
        pastTypes = this.pastTypes?.map { it.toEntity() },
        pastAbilities = this.pastAbilities?.map { it.toEntity() },
        cries = this.cries?.toEntity(),
        sprites = this.sprites?.toEntity(),
    )
}

fun NetworkNamedAPIResource.toEntity(): EntityNamedAPIResource {
    return EntityNamedAPIResource(
        name = this.name,
        url = this.url,
    )
}

fun NetworkPokemonAbility.toEntity(): EntityPokemonAbility {
    return EntityPokemonAbility(
        isHidden = this.isHidden,
        slot = this.slot,
        ability = this.ability?.toEntity(),
    )
}

fun NetworkVersionGameIndex.toEntity(): EntityVersionGameIndex {
    return EntityVersionGameIndex(
        gameIndex = this.gameIndex,
        version = this.version?.toEntity(),
    )
}

fun NetworkPokemonHeldItem.toEntity(): EntityPokemonHeldItem {
    return EntityPokemonHeldItem(
        item = this.item?.toEntity(),
        versionDetails = this.versionDetails?.map { it.toEntity() },
    )
}

fun NetworkPokemonHeldItemVersion.toEntity(): EntityPokemonHeldItemVersion {
    return EntityPokemonHeldItemVersion(
        version = this.version?.toEntity(),
        rarity = this.rarity,
    )
}

fun NetworkPokemonMove.toEntity(): EntityPokemonMove {
    return EntityPokemonMove(
        move = this.move?.toEntity(),
        versionGroupDetails = this.versionGroupDetails?.map { it.toEntity() },
    )
}

fun NetworkPokemonMoveVersion.toEntity(): EntityPokemonMoveVersion {
    return EntityPokemonMoveVersion(
        moveLearnMethod = this.moveLearnMethod?.toEntity(),
        versionGroup = this.versionGroup?.toEntity(),
        levelLearnedAt = this.levelLearnedAt,
        order = this.order,
    )
}

fun NetworkPokemonStat.toEntity(): EntityPokemonStat {
    return EntityPokemonStat(
        stat = this.stat?.toEntity(),
        effort= this.effort,
        baseStat = this.baseStat,
    )
}

fun NetworkPokemonType.toEntity(): EntityPokemonType {
    return EntityPokemonType(
        slot = this.slot,
        type = this.type?.toEntity(),
    )
}

fun NetworkPokemonPastType.toEntity(): EntityPokemonPastType {
    return EntityPokemonPastType(
        generation = this.generation?.toEntity(),
        types = this.types?.map { it.toEntity() },
    )
}

fun NetworkPokemonPastAbility.toEntity(): EntityPokemonPastAbility {
    return EntityPokemonPastAbility(
        generation = this.generation?.toEntity(),
        abilities = this.abilities?.map { it.toEntity() },
    )
}

fun NetworkPokemonCries.toEntity(): EntityPokemonCries {
    return EntityPokemonCries(
        latest = this.latest,
        legacy = this.legacy,
    )
}

fun NetworkPokemonSprites.toEntity(): EntityPokemonSprites {
    return EntityPokemonSprites(
        backDefault = this.backDefault,
        backShiny = this.backShiny,
        frontDefault = this.frontDefault,
        frontShiny = this.frontShiny,
        backFemale = this.backFemale,
        backShinyFemale = this.backShinyFemale,
        frontFemale = this.frontFemale,
        frontShinyFemale = this.frontShinyFemale,
        other = this.other?.toEntity(),
        versions = this.versions?.toEntity(),
    )
}

fun NetworkOtherGameSprites.toEntity(): EntityOtherGameSprites {
    return EntityOtherGameSprites(
        dreamWorld = this.dreamWorld?.toEntity(),
        home = this.home?.toEntity(),
        officialArtwork = this.officialArtwork?.toEntity(),
        showdown = this.showdown?.toEntity(),
    )
}

fun NetworkGameSprites.toEntity(): EntityGameSprites {
    return EntityGameSprites(
        animated = this.animated?.toEntity(),
        backDefault = this.backDefault,
        backGray = this.backGray,
        backTransparent = this.backTransparent,
        backFemale = this.backFemale,
        backShiny = this.backShiny,
        backShinyTransparent = this.backShinyTransparent,
        backShinyFemale = this.backShinyFemale,
        frontDefault = this.frontDefault,
        frontGray = this.frontGray,
        frontTransparent = this.frontTransparent,
        frontFemale = this.frontFemale,
        frontShiny = this.frontShiny,
        frontShinyTransparent = this.frontShinyTransparent,
        frontShinyFemale = this.frontShinyFemale,
    )
}

fun NetworkVersionGameSprites.toEntity(): EntityVersionGameSprites {
    return EntityVersionGameSprites(
        generationI = this.generationI?.toEntity(),
        generationIi = this.generationIi?.toEntity(),
        generationIii = this.generationIii?.toEntity(),
        generationIv = this.generationIv?.toEntity(),
        generationV = this.generationV?.toEntity(),
        generationVi = this.generationVi?.toEntity(),
        generationVii = this.generationVii?.toEntity(),
        generationViii = this.generationViii?.toEntity(),
    )
}

fun NetworkGenerationIGameSprites.toEntity(): EntityGenerationIGameSprites {
    return EntityGenerationIGameSprites(
        redBlue = this.redBlue?.toEntity(),
        yellow = this.yellow?.toEntity(),
    )
}

fun NetworkGenerationIiGameSprites.toEntity(): EntityGenerationIiGameSprites {
    return EntityGenerationIiGameSprites(
        crystal = this.crystal?.toEntity(),
        gold = this.gold?.toEntity(),
        silver = this.silver?.toEntity(),
    )
}

fun NetworkGenerationIiiGameSprites.toEntity(): EntityGenerationIiiGameSprites {
    return EntityGenerationIiiGameSprites(
        emerald = this.emerald?.toEntity(),
        fireredLeafgreen = this.fireredLeafgreen?.toEntity(),
        rubySapphire = this.rubySapphire?.toEntity(),
    )
}

fun NetworkGenerationIvGameSprites.toEntity(): EntityGenerationIvGameSprites {
    return EntityGenerationIvGameSprites(
        diamondPearl = this.diamondPearl?.toEntity(),
        heartgoldSoulsilver = this.heartgoldSoulsilver?.toEntity(),
        platinum = this.platinum?.toEntity()
    )
}

fun NetworkGenerationVGameSprites.toEntity(): EntityGenerationVGameSprites {
    return EntityGenerationVGameSprites(
        blackWhite = this.blackWhite?.toEntity(),
    )
}

fun NetworkGenerationViGameSprites.toEntity(): EntityGenerationViGameSprites {
    return EntityGenerationViGameSprites(
        omegaRubyAlphaSapphire = this.omegaRubyAlphaSapphire?.toEntity(),
        xY = this.xY?.toEntity(),
    )
}

fun NetworkGenerationViiGameSprites.toEntity(): EntityGenerationViiGameSprites {
    return EntityGenerationViiGameSprites(
        icons = this.icons?.toEntity(),
        ultraSunUltraMoon = this.ultraSunUltraMoon?.toEntity(),
    )
}

fun NetworkGenerationViiiGameSprites.toEntity(): EntityGenerationViiiGameSprites {
    return EntityGenerationViiiGameSprites(
        icons = this.icons?.toEntity(),
    )
}

fun NetworkBlackWhiteSprites.toEntity(): EntityBlackWhiteSprites {
    return EntityBlackWhiteSprites(
        animated = this.animated?.toEntity(),
        backDefault = this.backDefault,
        backFemale = this.backFemale,
        backShiny = this.backShiny,
        backShinyFemale = this.backShinyFemale,
        frontDefault = this.frontDefault,
        frontFemale = this.frontFemale,
        frontShiny = this.frontShiny,
        frontShinyFemale = this.frontShinyFemale,
    )
}

// Todo ---------- PokemonVariety toModel ----------

fun EntityPokemonVariety.toModel(): NetworkPokemonVariety {
    return NetworkPokemonVariety(
        id = this.id,
        name = this.name,
        baseExperience = this.baseExperience,
        height = this.height,
        isDefault = this.isDefault,
        order = this.order,
        weight = this.weight,
        species = this.species?.toModel(),
        abilities = this.abilities?.map{ it.toModel() },
        forms = this.forms?.map{ it.toModel() },
        gameIndices = this.gameIndices?.map{ it.toModel() },
        heldItems = this.heldItems?.map { it.toModel() },
        locationAreaEncounters = this.locationAreaEncounters,
        moves = this.moves?.map { it.toModel() },
        stats = this.stats?.map { it.toModel() },
        types = this.types?.map { it.toModel() },
        pastTypes = this.pastTypes?.map { it.toModel() },
        pastAbilities = this.pastAbilities?.map { it.toModel() },
        cries = this.cries?.toModel(),
        sprites = this.sprites?.toModel(),
    )
}


fun EntityNamedAPIResource.toModel(): NetworkNamedAPIResource {
    return NetworkNamedAPIResource(
        name = this.name,
        url = this.url,
    )
}

fun EntityPokemonAbility.toModel(): NetworkPokemonAbility {
    return NetworkPokemonAbility(
        isHidden = this.isHidden,
        slot = this.slot,
        ability = this.ability?.toModel(),
    )
}

fun EntityVersionGameIndex.toModel(): NetworkVersionGameIndex {
    return NetworkVersionGameIndex(
        gameIndex = this.gameIndex,
        version = this.version?.toModel(),
    )
}

fun EntityPokemonHeldItem.toModel(): NetworkPokemonHeldItem {
    return NetworkPokemonHeldItem(
        item = this.item?.toModel(),
        versionDetails = this.versionDetails?.map { it.toModel() },
    )
}

fun EntityPokemonHeldItemVersion.toModel(): NetworkPokemonHeldItemVersion {
    return NetworkPokemonHeldItemVersion(
        version = this.version?.toModel(),
        rarity = this.rarity,
    )
}

fun EntityPokemonMove.toModel(): NetworkPokemonMove {
    return NetworkPokemonMove(
        move = this.move?.toModel(),
        versionGroupDetails = this.versionGroupDetails?.map { it.toModel() },
    )
}

fun EntityPokemonMoveVersion.toModel(): NetworkPokemonMoveVersion {
    return NetworkPokemonMoveVersion(
        moveLearnMethod = this.moveLearnMethod?.toModel(),
        versionGroup = this.versionGroup?.toModel(),
        levelLearnedAt = this.levelLearnedAt,
        order = this.order,
    )
}

fun EntityPokemonStat.toModel(): NetworkPokemonStat {
    return NetworkPokemonStat(
        stat = this.stat?.toModel(),
        effort= this.effort,
        baseStat = this.baseStat,
    )
}

fun EntityPokemonType.toModel(): NetworkPokemonType {
    return NetworkPokemonType(
        slot = this.slot,
        type = this.type?.toModel(),
    )
}

fun EntityPokemonPastType.toModel(): NetworkPokemonPastType {
    return NetworkPokemonPastType(
        generation = this.generation?.toModel(),
        types = this.types?.map { it.toModel() },
    )
}

fun EntityPokemonPastAbility.toModel(): NetworkPokemonPastAbility {
    return NetworkPokemonPastAbility(
        generation = this.generation?.toModel(),
        abilities = this.abilities?.map { it.toModel() },
    )
}

fun EntityPokemonCries.toModel(): NetworkPokemonCries {
    return NetworkPokemonCries(
        latest = this.latest,
        legacy = this.legacy,
    )
}

fun EntityPokemonSprites.toModel(): NetworkPokemonSprites {
    return NetworkPokemonSprites(
        backDefault = this.backDefault,
        backShiny = this.backShiny,
        frontDefault = this.frontDefault,
        frontShiny = this.frontShiny,
        backFemale = this.backFemale,
        backShinyFemale = this.backShinyFemale,
        frontFemale = this.frontFemale,
        frontShinyFemale = this.frontShinyFemale,
        other = this.other?.toModel(),
        versions = this.versions?.toModel(),
    )
}

fun EntityOtherGameSprites.toModel(): NetworkOtherGameSprites {
    return NetworkOtherGameSprites(
        dreamWorld = this.dreamWorld?.toModel(),
        home = this.home?.toModel(),
        officialArtwork = this.officialArtwork?.toModel(),
        showdown = this.showdown?.toModel(),
    )
}

fun EntityGameSprites.toModel(): NetworkGameSprites {
    return NetworkGameSprites(
        animated = this.animated?.toModel(),
        backDefault = this.backDefault,
        backGray = this.backGray,
        backTransparent = this.backTransparent,
        backFemale = this.backFemale,
        backShiny = this.backShiny,
        backShinyTransparent = this.backShinyTransparent,
        backShinyFemale = this.backShinyFemale,
        frontDefault = this.frontDefault,
        frontGray = this.frontGray,
        frontTransparent = this.frontTransparent,
        frontFemale = this.frontFemale,
        frontShiny = this.frontShiny,
        frontShinyTransparent = this.frontShinyTransparent,
        frontShinyFemale = this.frontShinyFemale,
    )
}

fun EntityVersionGameSprites.toModel(): NetworkVersionGameSprites {
    return NetworkVersionGameSprites(
        generationI = this.generationI?.toModel(),
        generationIi = this.generationIi?.toModel(),
        generationIii = this.generationIii?.toModel(),
        generationIv = this.generationIv?.toModel(),
        generationV = this.generationV?.toModel(),
        generationVi = this.generationVi?.toModel(),
        generationVii = this.generationVii?.toModel(),
        generationViii = this.generationViii?.toModel(),
    )
}

fun EntityGenerationIGameSprites.toModel(): NetworkGenerationIGameSprites {
    return NetworkGenerationIGameSprites(
        redBlue = this.redBlue?.toModel(),
        yellow = this.yellow?.toModel(),
    )
}

fun EntityGenerationIiGameSprites.toModel(): NetworkGenerationIiGameSprites {
    return NetworkGenerationIiGameSprites(
        crystal = this.crystal?.toModel(),
        gold = this.gold?.toModel(),
        silver = this.silver?.toModel(),
    )
}

fun EntityGenerationIiiGameSprites.toModel(): NetworkGenerationIiiGameSprites {
    return NetworkGenerationIiiGameSprites(
        emerald = this.emerald?.toModel(),
        fireredLeafgreen = this.fireredLeafgreen?.toModel(),
        rubySapphire = this.rubySapphire?.toModel(),
    )
}

fun EntityGenerationIvGameSprites.toModel(): NetworkGenerationIvGameSprites {
    return NetworkGenerationIvGameSprites(
        diamondPearl = this.diamondPearl?.toModel(),
        heartgoldSoulsilver = this.heartgoldSoulsilver?.toModel(),
        platinum = this.platinum?.toModel()
    )
}

fun EntityGenerationVGameSprites.toModel(): NetworkGenerationVGameSprites {
    return NetworkGenerationVGameSprites(
        blackWhite = this.blackWhite?.toModel(),
    )
}

fun EntityGenerationViGameSprites.toModel(): NetworkGenerationViGameSprites {
    return NetworkGenerationViGameSprites(
        omegaRubyAlphaSapphire = this.omegaRubyAlphaSapphire?.toModel(),
        xY = this.xY?.toModel(),
    )
}

fun EntityGenerationViiGameSprites.toModel(): NetworkGenerationViiGameSprites {
    return NetworkGenerationViiGameSprites(
        icons = this.icons?.toModel(),
        ultraSunUltraMoon = this.ultraSunUltraMoon?.toModel(),
    )
}

fun EntityGenerationViiiGameSprites.toModel(): NetworkGenerationViiiGameSprites {
    return NetworkGenerationViiiGameSprites(
        icons = this.icons?.toModel(),
    )
}

fun EntityBlackWhiteSprites.toModel(): NetworkBlackWhiteSprites {
    return NetworkBlackWhiteSprites(
        animated = this.animated?.toModel(),
        backDefault = this.backDefault,
        backFemale = this.backFemale,
        backShiny = this.backShiny,
        backShinyFemale = this.backShinyFemale,
        frontDefault = this.frontDefault,
        frontFemale = this.frontFemale,
        frontShiny = this.frontShiny,
        frontShinyFemale = this.frontShinyFemale,
    )
}

// Todo ---------- PokemonSpecies toEntity ----------
fun NetworkPokemonSpecies.toEntity(): EntityPokemonSpecies {
    return EntityPokemonSpecies(
        id = this.id,
        name = this.name,
        order = this.order,
        genderRate = this.genderRate,
        captureRate = this.captureRate,
        baseHappiness = this.baseHappiness,
        isBaby = this.isBaby,
        isLegendary = this.isLegendary,
        isMythical = this.isMythical,
        hatchCounter = this.hatchCounter,
        hasGenderDifferences = this.hasGenderDifferences,
        formsSwitchable = this.formsSwitchable,
        growthRate = this.growthRate?.toEntity(), // GrowthRate
        pokedexNumbers = this.pokedexNumbers?.map { it.toEntity() },
        eggGroups = this.eggGroups?.map { it.toEntity() }, // EggGroup
        color = this.color?.toEntity(), // PokemonColor
        shape = this.shape?.toEntity(), // PokemonShape
        evolvesFromSpecies = this.evolvesFromSpecies?.toEntity(), // PokemonSpecies
        evolutionChain = this.evolutionChain?.toEntity(), // EvolutionChain
        habitat = this.habitat?.toEntity(), // PokemonHabitat
        generation = this.generation?.toEntity(), // Generation
        names = this.names?.map { it.toEntity() },
        palParkEncounters = this.palParkEncounters?.map { it.toEntity() },
        formDescriptions = this.formDescriptions?.map { it.toEntity() },
        genera = this.genera?.map { it.toEntity() },
        varieties = this.varieties?.map { it.toEntity() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toEntity() },
    )
}

fun NetworkPokemonSpeciesDexEntry.toEntity(): EntityPokemonSpeciesDexEntry {
    return EntityPokemonSpeciesDexEntry(
        entryNumber = this.entryNumber,
        pokedex = this.pokedex?.toEntity(),
    )
}

fun NetworkAPIResource.toEntity(): EntityAPIResource {
    return EntityAPIResource(
        url = this.url,
    )
}

fun NetworkName.toEntity(): EntityName {
    return EntityName(
        name = this.name,
        language = this.language?.toEntity(),
    )
}

fun NetworkPalParkEncounterArea.toEntity(): EntityPalParkEncounterArea {
    return EntityPalParkEncounterArea(
        baseScore = this.baseScore,
        rate = this.rate,
        area = this.area?.toEntity(),
    )
}

fun NetworkDescription.toEntity(): EntityDescription {
    return EntityDescription(
        description = this.description,
        language = this.language?.toEntity(),
    )
}

fun NetworkGenus.toEntity(): EntityGenus {
    return EntityGenus(
        genus = this.genus,
        language = this.language?.toEntity(),
    )
}

fun NetworkPokemonSpeciesVariety.toEntity(): EntityPokemonSpeciesVariety {
    return EntityPokemonSpeciesVariety(
        isDefault = this.isDefault,
        variety = this.variety?.toEntity(),
    )
}

fun NetworkPokemonSpeciesFlavorText.toEntity(): EntityPokemonSpeciesFlavorText {
    return EntityPokemonSpeciesFlavorText(
        flavorText = this.flavorText,
        language = this.language?.toEntity(),
        version = this.version?.toEntity(),
    )
}

// Todo ---------- PokemonSpecies toModel ----------
fun EntityPokemonSpecies.toModel(): NetworkPokemonSpecies {
    return NetworkPokemonSpecies(
        id = this.id,
        name = this.name,
        order = this.order,
        genderRate = this.genderRate,
        captureRate = this.captureRate,
        baseHappiness = this.baseHappiness,
        isBaby = this.isBaby,
        isLegendary = this.isLegendary,
        isMythical = this.isMythical,
        hatchCounter = this.hatchCounter,
        hasGenderDifferences = this.hasGenderDifferences,
        formsSwitchable = this.formsSwitchable,
        growthRate = this.growthRate?.toModel(), // GrowthRate
        pokedexNumbers = this.pokedexNumbers?.map { it.toModel() },
        eggGroups = this.eggGroups?.map { it.toModel() }, // EggGroup
        color = this.color?.toModel(), // PokemonColor
        shape = this.shape?.toModel(), // PokemonShape
        evolvesFromSpecies = this.evolvesFromSpecies?.toModel(), // PokemonSpecies
        evolutionChain = this.evolutionChain?.toModel(), // EvolutionChain
        habitat = this.habitat?.toModel(), // PokemonHabitat
        generation = this.generation?.toModel(), // Generation
        names = this.names?.map { it.toModel() },
        palParkEncounters = this.palParkEncounters?.map { it.toModel() },
        formDescriptions = this.formDescriptions?.map { it.toModel() },
        genera = this.genera?.map { it.toModel() },
        varieties = this.varieties?.map { it.toModel() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toModel() },
    )
}

fun EntityPokemonSpeciesDexEntry.toModel(): NetworkPokemonSpeciesDexEntry {
    return NetworkPokemonSpeciesDexEntry(
        entryNumber = this.entryNumber,
        pokedex = this.pokedex?.toModel(),
    )
}

fun EntityAPIResource.toModel(): NetworkAPIResource {
    return NetworkAPIResource(
        url = this.url,
    )
}

fun EntityName.toModel(): NetworkName {
    return NetworkName(
        name = this.name,
        language = this.language?.toModel(),
    )
}

fun EntityPalParkEncounterArea.toModel(): NetworkPalParkEncounterArea {
    return NetworkPalParkEncounterArea(
        baseScore = this.baseScore,
        rate = this.rate,
        area = this.area?.toModel(),
    )
}

fun EntityDescription.toModel(): NetworkDescription {
    return NetworkDescription(
        description = this.description,
        language = this.language?.toModel(),
    )
}

fun EntityGenus.toModel(): NetworkGenus {
    return NetworkGenus(
        genus = this.genus,
        language = this.language?.toModel(),
    )
}

fun EntityPokemonSpeciesVariety.toModel(): NetworkPokemonSpeciesVariety {
    return NetworkPokemonSpeciesVariety(
        isDefault = this.isDefault,
        variety = this.variety?.toModel(),
    )
}

fun EntityPokemonSpeciesFlavorText.toModel(): NetworkPokemonSpeciesFlavorText {
    return NetworkPokemonSpeciesFlavorText(
        flavorText = this.flavorText,
        language = this.language?.toModel(),
        version = this.version?.toModel(),
    )
}

// Todo ---------- Berry toEntity ----------
fun NetworkBerry.toEntity(): EntityBerry {
    return EntityBerry(
        id = this.id,
        name = this.name,
        growthTime = this.growthTime,
        maxHarvest = this.maxHarvest,
        naturalGiftPower = this.naturalGiftPower,
        size = this.size,
        smoothness = this.smoothness,
        soilDryness = this.soilDryness,
        firmness = this.firmness?.toEntity(), // BerryFirmness
        flavors = this.flavors?.map { it.toEntity() },
        item = this.item?.toEntity(), // Item
        naturalGiftType = this.naturalGiftType?.toEntity(), // Type
    )
}

fun NetworkBerryFlavorMap.toEntity(): EntityBerryFlavorMap {
    return EntityBerryFlavorMap(
        potency = this.potency,
        flavor = this.flavor?.toEntity(),
    )
}

// Todo ---------- Berry toModel ----------
fun EntityBerry.toModel(): NetworkBerry {
    return NetworkBerry(
        id = this.id,
        name = this.name,
        growthTime = this.growthTime,
        maxHarvest = this.maxHarvest,
        naturalGiftPower = this.naturalGiftPower,
        size = this.size,
        smoothness = this.smoothness,
        soilDryness = this.soilDryness,
        firmness = this.firmness?.toModel(), // BerryFirmness
        flavors = this.flavors?.map { it.toModel() },
        item = this.item?.toModel(), // Item
        naturalGiftType = this.naturalGiftType?.toModel(), // Type
    )
}

fun EntityBerryFlavorMap.toModel(): NetworkBerryFlavorMap {
    return NetworkBerryFlavorMap(
        potency = this.potency,
        flavor = this.flavor?.toModel(),
    )
}

// Todo ---------- Item toEntity ----------
fun NetworkItem.toEntity(): EntityItem {
    return EntityItem(
        id = this.id,
        name = this.name,
        cost = this.cost,
        flingPower = this.flingPower,
        flingEffect = this.flingEffect?.toEntity(), // ItemFlingEffect
        attributes = this.attributes?.map { it.toEntity() }, // ItemAttribute
        category = this.category?.toEntity(), // ItemCategory
        effectEntries = this.effectEntries?.map { it.toEntity() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toEntity() },
        gameIndices = this.gameIndices?.map { it.toEntity() },
        names = this.names?.map { it.toEntity() },
        heldByPokemon = this.heldByPokemon?.map { it.toEntity() },
        babyTriggerFor = this.babyTriggerFor?.toEntity(), // EvolutionChain
        sprites = this.sprites?.toEntity(),
        machines = this.machines?.map { it.toEntity() },
    )
}

fun NetworkVerboseEffect.toEntity(): EntityVerboseEffect {
    return EntityVerboseEffect(
        effect = this.effect,
        shortEffect = this.shortEffect,
        language = this.language?.toEntity(),
    )
}

fun NetworkVersionGroupFlavorText.toEntity(): EntityVersionGroupFlavorText {
    return EntityVersionGroupFlavorText(
        text = this.text,
        language = this.language?.toEntity(),
        versionGroup = this.versionGroup?.toEntity(),
    )
}

fun NetworkGenerationGameIndex.toEntity(): EntityGenerationGameIndex {
    return EntityGenerationGameIndex(
        gameIndex = this.gameIndex,
        generation = this.generation?.toEntity(),
    )
}

fun NetworkItemHolderPokemon.toEntity(): EntityItemHolderPokemon {
    return EntityItemHolderPokemon(
        pokemon = this.pokemon?.toEntity(),
        versionDetails = this.versionDetails?.map { it.toEntity() },
    )
}

fun NetworkItemHolderPokemonVersionDetail.toEntity(): EntityItemHolderPokemonVersionDetail {
    return EntityItemHolderPokemonVersionDetail(
        rarity = this.rarity,
        version = this.version?.toEntity()
    )
}

fun NetworkItemSprites.toEntity(): EntityItemSprites {
    return EntityItemSprites(
        default = this.default,
    )
}

fun NetworkMachineVersionDetail.toEntity(): EntityMachineVersionDetail {
    return EntityMachineVersionDetail(
        machine = this.machine?.toEntity(),
        versionGroup = this.versionGroup?.toEntity(),
    )
}

// Todo ---------- Item toModel ----------
fun EntityItem.toModel(): NetworkItem {
    return NetworkItem(
        id = this.id,
        name = this.name,
        cost = this.cost,
        flingPower = this.flingPower,
        flingEffect = this.flingEffect?.toModel(), // ItemFlingEffect
        attributes = this.attributes?.map { it.toModel() }, // ItemAttribute
        category = this.category?.toModel(), // ItemCategory
        effectEntries = this.effectEntries?.map { it.toModel() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toModel() },
        gameIndices = this.gameIndices?.map { it.toModel() },
        names = this.names?.map { it.toModel() },
        heldByPokemon = this.heldByPokemon?.map { it.toModel() },
        babyTriggerFor = this.babyTriggerFor?.toModel(), // EvolutionChain
        sprites = this.sprites?.toModel(),
        machines = this.machines?.map { it.toModel() },
    )
}

fun EntityVerboseEffect.toModel(): NetworkVerboseEffect {
    return NetworkVerboseEffect(
        effect = this.effect,
        shortEffect = this.shortEffect,
        language = this.language?.toModel(),
    )
}

fun EntityVersionGroupFlavorText.toModel(): NetworkVersionGroupFlavorText {
    return NetworkVersionGroupFlavorText(
        text = this.text,
        language = this.language?.toModel(),
        versionGroup = this.versionGroup?.toModel(),
    )
}

fun EntityGenerationGameIndex.toModel(): NetworkGenerationGameIndex {
    return NetworkGenerationGameIndex(
        gameIndex = this.gameIndex,
        generation = this.generation?.toModel(),
    )
}

fun EntityItemHolderPokemon.toModel(): NetworkItemHolderPokemon {
    return NetworkItemHolderPokemon(
        pokemon = this.pokemon?.toModel(),
        versionDetails = this.versionDetails?.map { it.toModel() },
    )
}

fun EntityItemHolderPokemonVersionDetail.toModel(): NetworkItemHolderPokemonVersionDetail {
    return NetworkItemHolderPokemonVersionDetail(
        rarity = this.rarity,
        version = this.version?.toModel()
    )
}

fun EntityItemSprites.toModel(): NetworkItemSprites {
    return NetworkItemSprites(
        default = this.default,
    )
}

fun EntityMachineVersionDetail.toModel(): NetworkMachineVersionDetail {
    return NetworkMachineVersionDetail(
        machine = this.machine?.toModel(),
        versionGroup = this.versionGroup?.toModel(),
    )
}

// Todo ---------- Move toEntity ----------
fun NetworkMove.toEntity(): EntityMove {
    return EntityMove(
        id = this.id,
        name = this.name,
        accuracy = this.accuracy,
        effectChance = this.effectChance,
        pp = this.pp,
        priority = this.priority,
        power = this.power,
        contestCombos = this.contestCombos?.toEntity(),
        contestType = this.contestType?.toEntity(), // ContestType
        contestEffect = this.contestEffect?.toEntity(), // ContestEffect
        superContestEffect = this.superContestEffect?.toEntity(), // SuperContestEffect
        damageClass = this.damageClass?.toEntity(), // MoveDamageClass
        effectEntries = this.effectEntries?.map { it.toEntity() },
        effectChanges = this.effectChanges?.map { it.toEntity() },
        generation = this.generation?.toEntity(), // Generation
        learnedByPokemon = this.learnedByPokemon?.map { it.toEntity() }, // PokemonVariety
        meta = this.meta?.toEntity(),
        names = this.names?.map { it.toEntity() },
        pastValues = this.pastValues?.map { it.toEntity() },
        statChanges = this.statChanges?.map { it.toEntity() },
        target = this.target?.toEntity(), // MoveTarget
        type = this.type?.toEntity(), // Type
        machines = this.machines?.map { it.toEntity() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toEntity() },
    )
}

fun NetworkContestComboSets.toEntity(): EntityContestComboSets {
    return EntityContestComboSets(
        normalSet = this.normalSet?.toEntity(),
        superSet = this.superSet?.toEntity(),
    )
}

fun NetworkContestComboDetail.toEntity(): EntityContestComboDetail {
    return EntityContestComboDetail(
        useBefore = this.useBefore?.map { it.toEntity() },
        useAfter = this.useAfter?.map { it.toEntity() },
    )
}

fun NetworkAbilityEffectChange.toEntity(): EntityAbilityEffectChange {
    return EntityAbilityEffectChange(
        effectEntries = this.effectEntries?.map { it.toEntity() },
        versionGroup = this.versionGroup?.toEntity(),
    )
}

fun NetworkEffect.toEntity(): EntityEffect {
    return EntityEffect(
        effect = this.effect,
        language = this.language?.toEntity(),
    )
}

fun NetworkMoveMetaData.toEntity(): EntityMoveMetaData {
    return EntityMoveMetaData(
        ailment = this.ailment?.toEntity(),
        category = this.category?.toEntity(),
        minHits = this.minHits,
        maxHits = this.maxHits,
        minTurns = this.minTurns,
        maxTurns = this.maxTurns,
        drain = this.drain,
        healing = this.healing,
        critRate = this.critRate,
        ailmentChance = this.ailmentChance,
        flinchChance = this.flinchChance,
        statChance = this.statChance,
    )
}

fun NetworkPastMoveStatValues.toEntity(): EntityPastMoveStatValues {
    return EntityPastMoveStatValues(
        accuracy = this.accuracy,
        effectChance = this.effectChance,
        power = this.power,
        pp = this.pp,
        effectEntries = this.effectEntries?.map { it.toEntity() },
        type = this.type?.toEntity(),
        versionGroup = this.versionGroup?.toEntity(),
    )
}

fun NetworkMoveStatChange.toEntity(): EntityMoveStatChange {
    return EntityMoveStatChange(
        change = this.change,
        stat = this.stat?.toEntity(),
    )
}

fun NetworkMoveFlavorText.toEntity(): EntityMoveFlavorText {
    return EntityMoveFlavorText(
        flavorText = this.flavorText,
        language = this.language?.toEntity(),
        versionGroup = this.versionGroup?.toEntity()
    )
}

// Todo ---------- Move toModel ----------
fun EntityMove.toModel(): NetworkMove {
    return NetworkMove(
        id = this.id,
        name = this.name,
        accuracy = this.accuracy,
        effectChance = this.effectChance,
        pp = this.pp,
        priority = this.priority,
        power = this.power,
        contestCombos = this.contestCombos?.toModel(),
        contestType = this.contestType?.toModel(), // ContestType
        contestEffect = this.contestEffect?.toModel(), // ContestEffect
        superContestEffect = this.superContestEffect?.toModel(), // SuperContestEffect
        damageClass = this.damageClass?.toModel(), // MoveDamageClass
        effectEntries = this.effectEntries?.map { it.toModel() },
        effectChanges = this.effectChanges?.map { it.toModel() },
        generation = this.generation?.toModel(), // Generation
        learnedByPokemon = this.learnedByPokemon?.map { it.toModel() }, // PokemonVariety
        meta = this.meta?.toModel(),
        names = this.names?.map { it.toModel() },
        pastValues = this.pastValues?.map { it.toModel() },
        statChanges = this.statChanges?.map { it.toModel() },
        target = this.target?.toModel(), // MoveTarget
        type = this.type?.toModel(), // Type
        machines = this.machines?.map { it.toModel() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toModel() },
    )
}

fun EntityContestComboSets.toModel(): NetworkContestComboSets {
    return NetworkContestComboSets(
        normalSet = this.normalSet?.toModel(),
        superSet = this.superSet?.toModel(),
    )
}

fun EntityContestComboDetail.toModel(): NetworkContestComboDetail {
    return NetworkContestComboDetail(
        useBefore = this.useBefore?.map { it.toModel() },
        useAfter = this.useAfter?.map { it.toModel() },
    )
}

fun EntityAbilityEffectChange.toModel(): NetworkAbilityEffectChange {
    return NetworkAbilityEffectChange(
        effectEntries = this.effectEntries?.map { it.toModel() },
        versionGroup = this.versionGroup?.toModel(),
    )
}

fun EntityEffect.toModel(): NetworkEffect {
    return NetworkEffect(
        effect = this.effect,
        language = this.language?.toModel(),
    )
}

fun EntityMoveMetaData.toModel(): NetworkMoveMetaData {
    return NetworkMoveMetaData(
        ailment = this.ailment?.toModel(),
        category = this.category?.toModel(),
        minHits = this.minHits,
        maxHits = this.maxHits,
        minTurns = this.minTurns,
        maxTurns = this.maxTurns,
        drain = this.drain,
        healing = this.healing,
        critRate = this.critRate,
        ailmentChance = this.ailmentChance,
        flinchChance = this.flinchChance,
        statChance = this.statChance,
    )
}

fun EntityPastMoveStatValues.toModel(): NetworkPastMoveStatValues {
    return NetworkPastMoveStatValues(
        accuracy = this.accuracy,
        effectChance = this.effectChance,
        power = this.power,
        pp = this.pp,
        effectEntries = this.effectEntries?.map { it.toModel() },
        type = this.type?.toModel(),
        versionGroup = this.versionGroup?.toModel(),
    )
}

fun EntityMoveStatChange.toModel(): NetworkMoveStatChange {
    return NetworkMoveStatChange(
        change = this.change,
        stat = this.stat?.toModel(),
    )
}

fun EntityMoveFlavorText.toModel(): NetworkMoveFlavorText {
    return NetworkMoveFlavorText(
        flavorText = this.flavorText,
        language = this.language?.toModel(),
        versionGroup = this.versionGroup?.toModel()
    )
}

// Todo ---------- VersionGroup toEntity ----------
fun NetworkVersionGroup.toEntity(): EntityVersionGroup {
    return EntityVersionGroup(
        id = this.id,
        name = this.name,
        order = this.order,
        generation = this.generation?.toEntity(), // Generation
        moveLearnMethods = this.moveLearnMethods?.map { it.toEntity() }, // MoveLearnMethod
        pokedexes = this.pokedexes?.map { it.toEntity() }, // Pokedex
        regions = this.regions?.map { it.toEntity() }, // Region
        versions = this.versions?.map { it.toEntity() }, // Version
    )
}

// Todo ---------- VersionGroup toModel ----------
fun EntityVersionGroup.toModel(): NetworkVersionGroup {
    return NetworkVersionGroup(
        id = this.id,
        name = this.name,
        order = this.order,
        generation = this.generation?.toModel(), // Generation
        moveLearnMethods = this.moveLearnMethods?.map { it.toModel() }, // MoveLearnMethod
        pokedexes = this.pokedexes?.map { it.toModel() }, // Pokedex
        regions = this.regions?.map { it.toModel() }, // Region
        versions = this.versions?.map { it.toModel() }, // Version
    )
}

// Todo ---------- Ability toEntity ----------
fun NetworkAbility.toEntity(): EntityAbility {
    return EntityAbility(
        id = this.id,
        name = this.name,
        isMainSeries = this.isMainSeries,
        generation = this.generation?.toEntity(), // Generation
        names = this.names?.map { it.toEntity() },
        effectEntries = this.effectEntries?.map { it.toEntity() },
        effectChanges = this.effectChanges?.map { it.toEntity() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toEntity() },
        pokemon = this.pokemon?.map { it.toEntity() },
    )
}

fun NetworkAbilityFlavorText.toEntity(): EntityAbilityFlavorText {
    return EntityAbilityFlavorText(
        flavorText = this.flavorText,
        language = this.language?.toEntity(),
        versionGroup = this.versionGroup?.toEntity(),
    )
}

fun NetworkAbilityPokemon.toEntity(): EntityAbilityPokemon {
    return EntityAbilityPokemon(
        isHidden = this.isHidden,
        slot = this.slot,
        pokemon = this.pokemon?.toEntity(),
    )
}

// Todo ---------- Ability toModel ----------
fun EntityAbility.toModel(): NetworkAbility {
    return NetworkAbility(
        id = this.id,
        name = this.name,
        isMainSeries = this.isMainSeries,
        generation = this.generation?.toModel(), // Generation
        names = this.names?.map { it.toModel() },
        effectEntries = this.effectEntries?.map { it.toModel() },
        effectChanges = this.effectChanges?.map { it.toModel() },
        flavorTextEntries = this.flavorTextEntries?.map { it.toModel() },
        pokemon = this.pokemon?.map { it.toModel() },
    )
}

fun EntityAbilityFlavorText.toModel(): NetworkAbilityFlavorText {
    return NetworkAbilityFlavorText(
        flavorText = this.flavorText,
        language = this.language?.toModel(),
        versionGroup = this.versionGroup?.toModel(),
    )
}

fun EntityAbilityPokemon.toModel(): NetworkAbilityPokemon {
    return NetworkAbilityPokemon(
        isHidden = this.isHidden,
        slot = this.slot,
        pokemon = this.pokemon?.toModel(),
    )
}

// Todo ---------- EvolutionChain toEntity ----------
fun NetworkEvolutionChain.toEntity(): EntityEvolutionChain {
    return EntityEvolutionChain(
        id = this.id,
        babyTriggerItem = this.babyTriggerItem?.toEntity(),
        chain = this.chain?.toEntity(),
    )
}

fun NetworkChainLink.toEntity(): EntityChainLink {
    return EntityChainLink(
        isBaby = this.isBaby,
        species = this.species?.toEntity(),
        evolutionDetails = this.evolutionDetails?.map { it.toEntity() },
        evolvesTo = this.evolvesTo?.map { it.toEntity() }
    )
}

fun NetworkEvolutionDetail.toEntity(): EntityEvolutionDetail {
    return EntityEvolutionDetail(
        trigger = this.trigger?.toEntity(),
        item = this.item?.toEntity(),
        gender = this.gender,
        heldItem = this.heldItem?.toEntity(),
        knownMove = this.knownMove?.toEntity(),
        knownMoveType = this.knownMoveType?.toEntity(),
        location = this.location?.toEntity(),
        minLevel = this.minLevel,
        minHappiness = this.minHappiness,
        minBeauty = this.minBeauty,
        minAffection = this.minAffection,
        partySpecies = this.partySpecies?.toEntity(),
        partyType = this.partyType?.toEntity(),
        relativePhysicalStats = this.relativePhysicalStats,
        timeOfDay = this.timeOfDay,
        tradeSpecies = this.tradeSpecies?.toEntity(),
        needsOverworldRain = this.needsOverworldRain,
        turnUpsideDown = this.turnUpsideDown,
    )
}

// Todo ---------- EvolutionChain toModel ----------
fun EntityEvolutionChain.toModel(): NetworkEvolutionChain {
    return NetworkEvolutionChain(
        id = this.id,
        babyTriggerItem = this.babyTriggerItem?.toModel(),
        chain = this.chain?.toModel(),
    )
}

fun EntityChainLink.toModel(): NetworkChainLink {
    return NetworkChainLink(
        isBaby = this.isBaby,
        species = this.species?.toModel(),
        evolutionDetails = this.evolutionDetails?.map { it.toModel() },
        evolvesTo = this.evolvesTo?.map { it.toModel() }
    )
}

fun EntityEvolutionDetail.toModel(): NetworkEvolutionDetail {
    return NetworkEvolutionDetail(
        trigger = this.trigger?.toModel(),
        item = this.item?.toModel(),
        gender = this.gender,
        heldItem = this.heldItem?.toModel(),
        knownMove = this.knownMove?.toModel(),
        knownMoveType = this.knownMoveType?.toModel(),
        location = this.location?.toModel(),
        minLevel = this.minLevel,
        minHappiness = this.minHappiness,
        minBeauty = this.minBeauty,
        minAffection = this.minAffection,
        partySpecies = this.partySpecies?.toModel(),
        partyType = this.partyType?.toModel(),
        relativePhysicalStats = this.relativePhysicalStats,
        timeOfDay = this.timeOfDay,
        tradeSpecies = this.tradeSpecies?.toModel(),
        needsOverworldRain = this.needsOverworldRain,
        turnUpsideDown = this.turnUpsideDown,
    )
}

// Todo ---------- Version toEntity ----------
fun NetworkVersion.toEntity(): EntityVersion {
    return EntityVersion(
        id = this.id,
        name = this.name,
        names = this.names?.map { it.toEntity() },
        versionGroup = this.versionGroup?.toEntity(),
    )
}

// Todo ---------- Version toModel ----------
fun EntityVersion.toModel(): NetworkVersion {
    return NetworkVersion(
        id = this.id,
        name = this.name,
        names = this.names?.map { it.toModel() },
        versionGroup = this.versionGroup?.toModel(),
    )
}

// Todo ---------- Generation toEntity ----------
fun NetworkGeneration.toEntity(): EntityGeneration {
    return EntityGeneration(
        id = this.id,
        name = this.name,
        abilities = this.abilities?.map { it.toEntity() },
        names = this.names?.map { it.toEntity() },
        mainRegion = this.mainRegion?.toEntity(),
        moves = this.moves?.map { it.toEntity() },
        pokemonSpecies = this.pokemonSpecies?.map { it.toEntity() },
        types = this.types?.map { it.toEntity() },
        versionGroups = this.versionGroups?.map { it.toEntity() },
    )
}

// Todo ---------- Generation toModel ----------
fun EntityGeneration.toModel(): NetworkGeneration {
    return NetworkGeneration(
        id = this.id,
        name = this.name,
        abilities = this.abilities?.map { it.toModel() },
        names = this.names?.map { it.toModel() },
        mainRegion = this.mainRegion?.toModel(),
        moves = this.moves?.map { it.toModel() },
        pokemonSpecies = this.pokemonSpecies?.map { it.toModel() },
        types = this.types?.map { it.toModel() },
        versionGroups = this.versionGroups?.map { it.toModel() },
    )
}

// Todo ---------- T toEntity ----------

// Todo ---------- T toModel ----------