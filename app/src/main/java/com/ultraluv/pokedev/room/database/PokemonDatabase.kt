package com.ultraluv.pokedev.room.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.ultraluv.pokedev.room.dao.AbilityDao
import com.ultraluv.pokedev.room.dao.BerryDao
import com.ultraluv.pokedev.room.dao.EvolutionChainDao
import com.ultraluv.pokedev.room.dao.GenerationDao
import com.ultraluv.pokedev.room.dao.GenerationsDao
import com.ultraluv.pokedev.room.dao.ItemDao
import com.ultraluv.pokedev.room.dao.MoveDao
import com.ultraluv.pokedev.room.dao.PokemonSpeciesDao
import com.ultraluv.pokedev.room.dao.PokemonVarietyDao
import com.ultraluv.pokedev.room.dao.VersionDao
import com.ultraluv.pokedev.room.dao.VersionGroupDao
import com.ultraluv.pokedev.room.entity.Ability
import com.ultraluv.pokedev.room.entity.Berry
import com.ultraluv.pokedev.room.entity.EvolutionChain
import com.ultraluv.pokedev.room.entity.Generation
import com.ultraluv.pokedev.room.entity.Generations
import com.ultraluv.pokedev.room.entity.Item
import com.ultraluv.pokedev.room.entity.Move
import com.ultraluv.pokedev.room.entity.PokemonSpecies
import com.ultraluv.pokedev.room.entity.PokemonVariety
import com.ultraluv.pokedev.room.entity.Version
import com.ultraluv.pokedev.room.entity.VersionGroup

@Database(
    entities = [
        PokemonVariety::class,
        PokemonSpecies::class,
        Berry::class,
        Item::class,
        Move::class,
        VersionGroup::class,
        Ability::class,
        EvolutionChain::class,
        Version::class,
        Generation::class,
        Generations::class,
    ],
    version = 1
)
@TypeConverters(Converters::class)
abstract class PokemonDatabase : RoomDatabase(){
    abstract fun pokemonVarietyDao(): PokemonVarietyDao

    abstract fun pokemonSpeciesDao(): PokemonSpeciesDao

    abstract fun berryDao(): BerryDao

    abstract fun itemDao(): ItemDao

    abstract fun moveDao(): MoveDao

    abstract fun versionGroupDao(): VersionGroupDao

    abstract fun abilityDao(): AbilityDao

    abstract fun evolutionChainDao(): EvolutionChainDao

    abstract fun versionDao(): VersionDao

    abstract fun generationDao(): GenerationDao

    abstract fun generationsDao(): GenerationsDao


}