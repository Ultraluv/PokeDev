package com.ultraluv.pokedev.di

import android.content.Context
import androidx.room.Room
import com.google.gson.FieldNamingPolicy
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.ultraluv.pokedev.datastore.SettingsRepository
import com.ultraluv.pokedev.network.api.PokeApiService
import com.ultraluv.pokedev.network.api.PokemonRepository
import com.ultraluv.pokedev.room.dao.AbilityDao
import com.ultraluv.pokedev.room.dao.PokemonVarietyDao
import com.ultraluv.pokedev.room.dao.PokemonSpeciesDao
import com.ultraluv.pokedev.room.dao.BerryDao
import com.ultraluv.pokedev.room.dao.EvolutionChainDao
import com.ultraluv.pokedev.room.dao.GenerationDao
import com.ultraluv.pokedev.room.dao.GenerationsDao
import com.ultraluv.pokedev.room.dao.ItemDao
import com.ultraluv.pokedev.room.dao.MoveDao
import com.ultraluv.pokedev.room.dao.VersionDao
import com.ultraluv.pokedev.room.dao.VersionGroupDao
import com.ultraluv.pokedev.room.database.PokemonDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Provides
    @Singleton
    fun provideSettingsRepository(
        @ApplicationContext context: Context
    ): SettingsRepository = SettingsRepository(context)

    @Provides
    @Singleton
    fun provideGson(): Gson = GsonBuilder()
        .setFieldNamingPolicy(FieldNamingPolicy.LOWER_CASE_WITH_UNDERSCORES)
        .create()

    @Provides
    @Singleton
    fun provideRetrofit(gson: Gson): Retrofit = Retrofit.Builder()
        .baseUrl("https://pokeapi.co/api/v2/")
        .addConverterFactory(GsonConverterFactory.create(gson))
        .build()

    @Provides
    @Singleton
    fun providePokeApiService(retrofit: Retrofit): PokeApiService =
        retrofit.create(PokeApiService::class.java)

    @Provides
    @Singleton
    fun providePokemonRepository(api: PokeApiService): PokemonRepository =
        PokemonRepository(api)

    @Provides
    @Singleton
    fun providePokemonDatabase(
        @ApplicationContext context: Context
    ): PokemonDatabase {
        return Room.databaseBuilder(
                context,
                PokemonDatabase::class.java,
                "pokemon_database"
            ).fallbackToDestructiveMigration(false)
            .build()
    }

    @Provides
    fun providePokemonVarietyDao(
        database: PokemonDatabase
    ): PokemonVarietyDao = database.pokemonVarietyDao()

    @Provides
    fun providePokemonSpeciesDao(
        database: PokemonDatabase
    ): PokemonSpeciesDao = database.pokemonSpeciesDao()

    @Provides
    fun provideBerryDao(
        database: PokemonDatabase
    ): BerryDao = database.berryDao()

    @Provides
    fun provideItemDao(
        database: PokemonDatabase
    ): ItemDao = database.itemDao()

    @Provides
    fun provideMoveDao(
        database: PokemonDatabase
    ): MoveDao = database.moveDao()

    @Provides
    fun provideVersionGroupDao(
        database: PokemonDatabase
    ): VersionGroupDao = database.versionGroupDao()

    @Provides
    fun provideAbilityDao(
        database: PokemonDatabase
    ): AbilityDao = database.abilityDao()

    @Provides
    fun provideEvolutionChainDao(
        database: PokemonDatabase
    ): EvolutionChainDao = database.evolutionChainDao()

    @Provides
    fun provideVersionDao(
        database: PokemonDatabase
    ): VersionDao = database.versionDao()

    @Provides
    fun provideGenerationDao(
        database: PokemonDatabase
    ): GenerationDao = database.generationDao()

    @Provides
    fun provideGenerationsDao(
        database: PokemonDatabase
    ): GenerationsDao = database.generationsDao()


}