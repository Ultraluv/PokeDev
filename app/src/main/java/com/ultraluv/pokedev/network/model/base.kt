package com.ultraluv.pokedev.network.model

import kotlinx.serialization.Serializable

@Serializable
public sealed interface Model {
  public val id: Int?
}

@Serializable
public sealed interface NamedModel : Model {
  public val name: String?
}

@Serializable
data class NamedAPIResourceList(
  val count: Int? = null,
  val next: String? = null,
  val previous: String? = null,
  val results: List<NamedAPIResource>? = emptyList(),
)

@Serializable
data class APIResourceList(
  val count: Int? = null,
  val next: String? = null,
  val previous: String? = null,
  val results: List<APIResource>? = emptyList(),
)

@Serializable
data class NamedAPIResource(
  val name: String? = null,
  val url: String? = null,
)

@Serializable
data class APIResource(
  val url: String? = null,
)