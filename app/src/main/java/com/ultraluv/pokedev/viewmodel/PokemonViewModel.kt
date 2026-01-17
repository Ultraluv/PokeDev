package com.ultraluv.pokedev.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import com.ultraluv.pokedev.mapper.toEntity
import com.ultraluv.pokedev.mapper.toModel
import com.ultraluv.pokedev.network.api.PokemonRepository
import com.ultraluv.pokedev.network.model.Berry
import com.ultraluv.pokedev.network.model.Item
import com.ultraluv.pokedev.network.model.Move
import com.ultraluv.pokedev.network.model.NamedAPIResource
import com.ultraluv.pokedev.network.model.PokemonSpecies
import com.ultraluv.pokedev.network.model.PokemonVariety
import com.ultraluv.pokedev.network.model.VersionGroup
import com.ultraluv.pokedev.network.model.Ability
import com.ultraluv.pokedev.network.model.EvolutionChain
import com.ultraluv.pokedev.network.model.Generation
import com.ultraluv.pokedev.network.model.Version
import com.ultraluv.pokedev.room.database.PokemonDatabase
import com.ultraluv.pokedev.room.entity.Generations
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject
import kotlin.collections.plus

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val repository: PokemonRepository,
    private val database: PokemonDatabase,
) : ViewModel() {

    // -------------------- PagingFlow --------------------

    // GetPokemonPagingFlowNamed
    val pokemonPagingFlowNamed: Flow<PagingData<NamedAPIResource>> =
        repository.getPagedNamed("pokemon").cachedIn(viewModelScope)

    // GetBerryPagingFlowNamed
    val berryPagingFlowNamed: Flow<PagingData<NamedAPIResource>> =
        repository.getPagedNamed("berry").cachedIn(viewModelScope)

    // GetItemPagingFlowNamed
    val itemPagingFlowNamed: Flow<PagingData<NamedAPIResource>> =
        repository.getPagedNamed("item").cachedIn(viewModelScope)

    // GetMovePagingFlowNamed
    val movePagingFlowNamed: Flow<PagingData<NamedAPIResource>> =
        repository.getPagedNamed("move").cachedIn(viewModelScope)

    // -------------------- EndPagingFlow --------------------

    // Todo <T>

    // -------------------- State --------------------

    // GetPokemonState
    private val _statePokemon =
        MutableStateFlow<Map<String, GetPokemonState>>(emptyMap())
    val statePokemon: StateFlow<Map<String, GetPokemonState>> =
        _statePokemon.asStateFlow()

    fun getPokemon(idOrName: String) {
        if(statePokemon.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _statePokemon.update { it + (idOrName to GetPokemonState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.pokemonVarietyDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetPokemonState Local",idOrName)
                    _statePokemon.update { it + (idOrName to GetPokemonState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getPokemon(idOrName)
                Log.e("GetPokemonState",idOrName)

                withContext(Dispatchers.IO) {
                    database.pokemonVarietyDao().insertAll(remote.toEntity())
                }

                _statePokemon.update { it + (idOrName to GetPokemonState.Success(remote)) }
            } catch (e: Exception) {
                Log.e("GetPokemonState Error",e.toString())
                _statePokemon.update {
                    it + (idOrName to GetPokemonState.Error(e.message ?: "GetPokemonState error"))
                }
            }
        }
    }

    // GetSpeciesState
    private val _statePokemonSpecies =
        MutableStateFlow<Map<String, GetPokemonSpeciesState>>(emptyMap())
    val statePokemonSpecies: StateFlow<Map<String, GetPokemonSpeciesState>> =
        _statePokemonSpecies.asStateFlow()

    fun getPokemonSpecies(idOrName: String) {
        if(statePokemonSpecies.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _statePokemonSpecies.update { it + (idOrName to GetPokemonSpeciesState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.pokemonSpeciesDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetPokemonSpeciesState Local",idOrName)
                    _statePokemonSpecies.update { it + (idOrName to GetPokemonSpeciesState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getPokemonSpecies(idOrName)
                Log.e("GetPokemonSpeciesState",idOrName)

                withContext(Dispatchers.IO) {
                    database.pokemonSpeciesDao().insertAll(remote.toEntity())
                }

                _statePokemonSpecies.update { it + (idOrName to GetPokemonSpeciesState.Success(remote)) }
            } catch (e: Exception) {
                _statePokemonSpecies.update {
                    it + (idOrName to GetPokemonSpeciesState.Error(e.message ?: "GetPokemonSpeciesState error"))
                }
            }
        }
    }

    // GetBerryState
    private val _stateBerry =
        MutableStateFlow<Map<String, GetBerryState>>(emptyMap())
    val stateBerry: StateFlow<Map<String, GetBerryState>> =
        _stateBerry.asStateFlow()

    fun getBerry(idOrName: String) {
        if(stateBerry.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _stateBerry.update { it + (idOrName to GetBerryState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.berryDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetBerryState Local",idOrName)
                    _stateBerry.update { it + (idOrName to GetBerryState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getBerry(idOrName)
                Log.e("GetBerryState",idOrName)

                withContext(Dispatchers.IO) {
                    database.berryDao().insertAll(remote.toEntity())
                }

                _stateBerry.update { it + (idOrName to GetBerryState.Success(remote)) }
            } catch (e: Exception) {
                _stateBerry.update {
                    it + (idOrName to GetBerryState.Error(e.message ?: "GetBerryState error"))
                }
            }
        }
    }

    // GetItemState
    private val _stateItem =
        MutableStateFlow<Map<String, GetItemState>>(emptyMap())
    val stateItem: StateFlow<Map<String, GetItemState>> =
        _stateItem.asStateFlow()

    fun getItem(idOrName: String) {
        if(stateItem.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _stateItem.update { it + (idOrName to GetItemState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.itemDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetItemState Local",idOrName)
                    _stateItem.update { it + (idOrName to GetItemState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getItem(idOrName)
                Log.e("GetItemState",idOrName)

                withContext(Dispatchers.IO) {
                    database.itemDao().insertAll(remote.toEntity())
                }

                _stateItem.update { it + (idOrName to GetItemState.Success(remote)) }
            } catch (e: Exception) {
                _stateItem.update {
                    it + (idOrName to GetItemState.Error(e.message ?: "GetItemByNameState error"))
                }
            }
        }
    }

    // GetMoveState
    private val _stateMove =
        MutableStateFlow<Map<String, GetMoveState>>(emptyMap())
    val stateMove: StateFlow<Map<String, GetMoveState>> =
        _stateMove.asStateFlow()

    fun getMove(idOrName: String) {
        if(stateMove.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _stateMove.update { it + (idOrName to GetMoveState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.moveDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetMoveState Local",idOrName)
                    _stateMove.update { it + (idOrName to GetMoveState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getMove(idOrName)
                Log.e("GetMoveState",idOrName)

                withContext(Dispatchers.IO) {
                    database.moveDao().insertAll(remote.toEntity())
                }

                _stateMove.update { it + (idOrName to GetMoveState.Success(remote)) }
            } catch (e: Exception) {
                _stateMove.update {
                    it + (idOrName to GetMoveState.Error(e.message ?: "GetMoveState error"))
                }
            }
        }
    }

    // GetGenerationsState fuck shit !!!
    private val _stateGenerations = MutableStateFlow<GetGenerationsState>(GetGenerationsState.Idle)
    val stateGenerations: StateFlow<GetGenerationsState> = _stateGenerations

    fun getGenerations() {
        viewModelScope.launch {
            _stateGenerations.value = GetGenerationsState.Loading
            try {
                val local = withContext(Dispatchers.IO) {
                    database.generationsDao().getAll()
                }

                if (local.isNotEmpty()) {
                    Log.e("getGenerations Local", "Success")
                    _stateGenerations.value = GetGenerationsState.Success(local)
                    return@launch
                }

                val namedList = repository.getNamedList("generation")

                val generations: List<Generations> = namedList.map {
                    Generations(
                        name = it.name,
                        url = it.url!! // (O.o) shit
                    )
                }

                generations.map {
                    withContext(Dispatchers.IO) {
                        database.generationsDao().insertAll(
                            Generations(
                                name = it.name,
                                url = it.url
                            )
                        )
                    }
                }

                _stateGenerations.value = GetGenerationsState.Success(generations)
            } catch (e: Exception) {
                _stateGenerations.value = GetGenerationsState.Error(e.message ?: "GetGenerationsState error")
            }
        }
    }

    // GetVersionGroupState
    private val _stateVersionGroup =
        MutableStateFlow<Map<String, GetVersionGroupState>>(emptyMap())
    val stateVersionGroup: StateFlow<Map<String, GetVersionGroupState>> =
        _stateVersionGroup.asStateFlow()

    fun getVersionGroup(idOrName: String) {
        if(stateVersionGroup.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _stateVersionGroup.update { it + (idOrName to GetVersionGroupState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.versionGroupDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetVersionGroupState Local",idOrName)
                    _stateVersionGroup.update { it + (idOrName to GetVersionGroupState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getVersionGroup(idOrName)
                Log.e("GetVersionGroupState",idOrName)

                withContext(Dispatchers.IO) {
                    database.versionGroupDao().insertAll(remote.toEntity())
                }

                _stateVersionGroup.update { it + (idOrName to GetVersionGroupState.Success(remote)) }
            } catch (e: Exception) {
                _stateVersionGroup.update {
                    it + (idOrName to GetVersionGroupState.Error(e.message ?: "GetVersionGroupState error"))
                }
            }
        }
    }

    // GetAbilityState
    private val _stateAbility =
        MutableStateFlow<Map<String, GetAbilityState>>(emptyMap())
    val stateAbility: StateFlow<Map<String, GetAbilityState>> =
        _stateAbility.asStateFlow()

    fun getAbility(idOrName: String) {
        if(stateAbility.value.containsKey(idOrName)) return
        viewModelScope.launch {
            _stateAbility.update { it + (idOrName to GetAbilityState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.abilityDao().findByName(idOrName)
                }

                if (local != null) {
                    Log.e("GetAbilityState Local",idOrName)
                    _stateAbility.update { it + (idOrName to GetAbilityState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getAbility(idOrName)
                Log.e("GetAbilityState",idOrName)

                withContext(Dispatchers.IO) {
                    database.abilityDao().insertAll(remote.toEntity())
                }

                _stateAbility.update { it + (idOrName to GetAbilityState.Success(remote)) }
            } catch (e: Exception) {
                _stateAbility.update {
                    it + (idOrName to GetAbilityState.Error(e.message ?: "GetAbilityState error"))
                }
            }
        }
    }

    // GetEvolutionChain
    private val _stateEvolutionChain =
        MutableStateFlow<Map<String, GetEvolutionChainState>>(emptyMap())
    val stateEvolutionChain: StateFlow<Map<String, GetEvolutionChainState>> =
        _stateEvolutionChain.asStateFlow()

    fun getEvolutionChain(id: String) {
        if(stateEvolutionChain.value.containsKey(id)) return
        viewModelScope.launch {
            _stateEvolutionChain.update { it + (id to GetEvolutionChainState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.evolutionChainDao().findByName(id)
                }

                if (local != null) {
                    Log.e("GetEvolutionChainState Local",id)
                    _stateEvolutionChain.update { it + (id to GetEvolutionChainState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getEvolutionChain(id)
                Log.e("GetEvolutionChainState",id)

                withContext(Dispatchers.IO) {
                    database.evolutionChainDao().insertAll(remote.toEntity())
                }

                _stateEvolutionChain.update { it + (id to GetEvolutionChainState.Success(remote)) }
            } catch (e: Exception) {
                _stateEvolutionChain.update {
                    it + (id to GetEvolutionChainState.Error(e.message ?: "GetEvolutionChainState error"))
                }
            }
        }
    }

    // GetVersion
    private val _stateVersion =
        MutableStateFlow<Map<String, GetVersionState>>(emptyMap())
    val stateVersion: StateFlow<Map<String, GetVersionState>> =
        _stateVersion.asStateFlow()

    fun getVersion(id: String) {
        if(stateEvolutionChain.value.containsKey(id)) return
        viewModelScope.launch {
            _stateVersion.update { it + (id to GetVersionState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.versionDao().findByName(id)
                }

                if (local != null) {
                    Log.e("GetVersionState Local",id)
                    _stateVersion.update { it + (id to GetVersionState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getVersion(id)
                Log.e("GetVersionState",id)

                withContext(Dispatchers.IO) {
                    database.versionDao().insertAll(remote.toEntity())
                }

                _stateVersion.update { it + (id to GetVersionState.Success(remote)) }
            } catch (e: Exception) {
                _stateVersion.update {
                    it + (id to GetVersionState.Error(e.message ?: "GetVersionState error"))
                }
            }
        }
    }

    // GetGeneration
    private val _stateGeneration =
        MutableStateFlow<Map<String, GetGenerationState>>(emptyMap())
    val stateGeneration: StateFlow<Map<String, GetGenerationState>> =
        _stateGeneration.asStateFlow()

    fun getGeneration(id: String) {
        if(stateEvolutionChain.value.containsKey(id)) return
        viewModelScope.launch {
            _stateGeneration.update { it + (id to GetGenerationState.Loading) }
            try {
                val local = withContext(Dispatchers.IO) {
                    database.generationDao().findByName(id)
                }

                if (local != null) {
                    Log.e("GetGenerationState Local",id)
                    _stateGeneration.update { it + (id to GetGenerationState.Success(local.toModel())) }
                    return@launch
                }

                val remote = repository.getGeneration(id)
                Log.e("GetGenerationState",id)

                withContext(Dispatchers.IO) {
                    database.generationDao().insertAll(remote.toEntity())
                }

                _stateGeneration.update { it + (id to GetGenerationState.Success(remote)) }
            } catch (e: Exception) {
                _stateGeneration.update {
                    it + (id to GetGenerationState.Error(e.message ?: "GetGenerationState error"))
                }
            }
        }
    }

    // Todo ------------------------------------------------------------

    // -------------------- EndState --------------------

}

// -------------------- State -------------------- \\
sealed class GetPokemonState {
    object Idle : GetPokemonState()
    object Loading : GetPokemonState()
    data class Success(val pokemon: PokemonVariety) : GetPokemonState()
    data class Error(val message: String) : GetPokemonState()
}

sealed class GetPokemonSpeciesState {
    object Idle : GetPokemonSpeciesState()
    object Loading : GetPokemonSpeciesState()
    data class Success(val pokemonSpecies: PokemonSpecies) : GetPokemonSpeciesState()
    data class Error(val message: String) : GetPokemonSpeciesState()
}

sealed class GetBerryState {
    object Idle : GetBerryState()
    object Loading : GetBerryState()
    data class Success(val berry: Berry) : GetBerryState()
    data class Error(val message: String) : GetBerryState()
}

sealed class GetItemState {
    object Idle : GetItemState()
    object Loading : GetItemState()
    data class Success(val item: Item) : GetItemState()
    data class Error(val message: String) : GetItemState()
}

sealed class GetMoveState {
    object Idle : GetMoveState()
    object Loading : GetMoveState()
    data class Success(val move: Move) : GetMoveState()
    data class Error(val message: String) : GetMoveState()
}

sealed class GetGenerationsState {
    object Idle : GetGenerationsState()
    object Loading : GetGenerationsState()
    data class Success(val generation: List<Generations>) : GetGenerationsState()
    data class Error(val message: String) : GetGenerationsState()
}

sealed class GetVersionGroupState {
    object Idle : GetVersionGroupState()
    object Loading : GetVersionGroupState()
    data class Success(val versionGroup: VersionGroup) : GetVersionGroupState()
    data class Error(val message: String) : GetVersionGroupState()
}

sealed class GetAbilityState {
    object Idle : GetAbilityState()
    object Loading : GetAbilityState()
    data class Success(val ability: Ability) : GetAbilityState()
    data class Error(val message: String) : GetAbilityState()
}

sealed class GetEvolutionChainState {
    object Idle : GetEvolutionChainState()
    object Loading : GetEvolutionChainState()
    data class Success(val evolutionChain: EvolutionChain) : GetEvolutionChainState()
    data class Error(val message: String) : GetEvolutionChainState()
}

sealed class GetVersionState {
    object Idle : GetVersionState()
    object Loading : GetVersionState()
    data class Success(val version: Version) : GetVersionState()
    data class Error(val message: String) : GetVersionState()
}

sealed class GetGenerationState {
    object Idle : GetGenerationState()
    object Loading : GetGenerationState()
    data class Success(val generation: Generation) : GetGenerationState()
    data class Error(val message: String) : GetGenerationState()
}

// Todo -------------------------------------------------------------------

