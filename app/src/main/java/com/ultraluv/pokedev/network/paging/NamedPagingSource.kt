package com.ultraluv.pokedev.network.paging

import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.ultraluv.pokedev.network.api.PokeApiService
import com.ultraluv.pokedev.network.model.NamedAPIResource

class NamedPagingSource(
    private val api: PokeApiService,
    private val type: String,
) : PagingSource<Int, NamedAPIResource>() {

    override suspend fun load(params: LoadParams<Int>): LoadResult<Int, NamedAPIResource> {
        return try {
            val offset = params.key ?: 0
            val limit = params.loadSize

            val response = api.getNamedPagingFlow(type, limit, offset)

            LoadResult.Page(
                data = response.results as List<NamedAPIResource>,
                prevKey = if (offset == 0) null else offset - limit,
                nextKey = if (response.next == null) null else offset + limit
            )
        } catch (e: Exception) {
            LoadResult.Error(e)
        }
    }

    override fun getRefreshKey(state: PagingState<Int, NamedAPIResource>): Int? {
        return state.anchorPosition?.let { anchorPos ->
            val page = state.closestPageToPosition(anchorPos)
            page?.prevKey?.plus(page.data.size) ?: page?.nextKey?.minus(page.data.size)
        }
    }
}