package com.ultraluv.pokedev.network.api

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.ultraluv.pokedev.network.model.APIResource
import com.ultraluv.pokedev.network.model.NamedAPIResource
import com.ultraluv.pokedev.network.paging.NamedPagingSource
import com.ultraluv.pokedev.network.paging.UnNamedPagingSource
import com.ultraluv.pokedev.room.entity.Generations
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PokemonRepository @Inject constructor(
    private val apiService: PokeApiService
) {

    // -------------------- Paging --------------------
    fun getPagedNamed(type: String): Flow<PagingData<NamedAPIResource>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 20,
                initialLoadSize = 100,
                enablePlaceholders = true,
                maxSize = 1000
            ),
            pagingSourceFactory = { NamedPagingSource(apiService, type) }
        ).flow
    }

    fun getPagedUnNamed(type: String): Flow<PagingData<APIResource>> {
        return Pager(
            config = PagingConfig(
                pageSize = 20,
                prefetchDistance = 20,
                initialLoadSize = 100,
                enablePlaceholders = true,
                maxSize = 1000
            ),
            pagingSourceFactory = { UnNamedPagingSource(apiService, type) }
        ).flow
    }

    // -------------------- List --------------------

    suspend fun getNamedList(endpoint: String): List<NamedAPIResource> {
        return apiService.getNamedList(endpoint).results ?: emptyList()
    }

    // -------------------- EndPaging --------------------



    // -------------------- Request --------------------
    suspend fun getPokemon(idOrName: String) = apiService.getPokemon(idOrName)

    suspend fun getPokemonSpecies(idOrName: String) = apiService.getPokemonSpecies(idOrName)

    suspend fun getBerry(idOrName: String) = apiService.getBerry(idOrName)

    suspend fun getItem(idOrName: String) = apiService.getItem(idOrName)

    suspend fun getMove(idOrName: String) = apiService.getMove(idOrName)

    suspend fun getVersionGroup(idOrName: String) = apiService.getVersionGroup(idOrName)

    suspend fun getAbility(idOrName: String) = apiService.getAbility(idOrName)

    suspend fun getEvolutionChain(id: String) = apiService.getEvolutionChain(id)

    suspend fun getVersion(id: String) = apiService.getVersion(id)

    suspend fun getGeneration(id: String) = apiService.getGeneration(id)




    // Todo ---------------------------------------------------





    // -------------------- EndRequest --------------------
}