package com.ultraluv.pokedev.util.base

import com.ultraluv.pokedev.network.model.ChainLink
import com.ultraluv.pokedev.network.model.NamedAPIResource

fun extractEvolutionChain(chainLink: ChainLink): List<NamedAPIResource> {
    val result = mutableListOf<NamedAPIResource>()

    chainLink.species?.let { result.add(it) }

    chainLink.evolvesTo?.forEach { evolves ->
        result.addAll(extractEvolutionChain(evolves))
    }

    return result
}