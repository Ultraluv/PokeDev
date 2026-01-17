package com.ultraluv.pokedev.network.api

import com.ultraluv.pokedev.network.model.APIResourceList
import com.ultraluv.pokedev.network.model.Ability
import com.ultraluv.pokedev.network.model.Berry
import com.ultraluv.pokedev.network.model.EvolutionChain
import com.ultraluv.pokedev.network.model.Generation
import com.ultraluv.pokedev.network.model.Item
import com.ultraluv.pokedev.network.model.Move
import com.ultraluv.pokedev.network.model.NamedAPIResourceList
import com.ultraluv.pokedev.network.model.PokemonSpecies
import com.ultraluv.pokedev.network.model.PokemonVariety
import com.ultraluv.pokedev.network.model.Version
import com.ultraluv.pokedev.network.model.VersionGroup
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokeApiService {

    // -------------------- Paging --------------------
    @GET("{type}")
    suspend fun getNamedPagingFlow(
        @Path("type") type: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): NamedAPIResourceList

    @GET("{type}")
    suspend fun getUnNamedPagingFlow(
        @Path("type") type: String,
        @Query("limit") limit: Int,
        @Query("offset") offset: Int
    ): APIResourceList

    // -------------------- List --------------------

    @GET("{endpoint}")
    suspend fun getNamedList(
        @Path("endpoint") endpoint: String
    ): NamedAPIResourceList

    // -------------------- EndPaging --------------------



    // -------------------- Request --------------------
    @GET("pokemon/{idOrName}")
    suspend fun getPokemon(@Path("idOrName") idOrName: String): PokemonVariety

    @GET("pokemon-species/{idOrName}")
    suspend fun getPokemonSpecies(@Path("idOrName") idOrName: String): PokemonSpecies

    @GET("berry/{idOrName}")
    suspend fun getBerry(@Path("idOrName") idOrName: String): Berry

    @GET("item/{idOrName}")
    suspend fun getItem(@Path("idOrName") idOrName: String): Item

    @GET("move/{idOrName}")
    suspend fun getMove(@Path("idOrName") idOrName: String): Move

    @GET("version-group/{idOrName}")
    suspend fun getVersionGroup(@Path("idOrName") idOrName: String): VersionGroup

    @GET("ability/{idOrName}")
    suspend fun getAbility(@Path("idOrName") idOrName: String): Ability

    @GET("evolution-chain/{id}")
    suspend fun getEvolutionChain(@Path("id") id: String): EvolutionChain

    @GET("version/{id}")
    suspend fun getVersion(@Path("id") id: String): Version

    @GET("generation/{id}")
    suspend fun getGeneration(@Path("id") id: String): Generation




    // Todo ------------------------------------------------------------



    // -------------------- EndRequest --------------------
}