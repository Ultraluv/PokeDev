package com.ultraluv.pokedev.ui.screen.main

import com.ultraluv.pokedev.R

val bottomScreenItems = listOf(
    ScreenLists.HomeScreen,
    ScreenLists.BoxScreen,
    ScreenLists.LocalLinkScreen,
)

val homeSubScreenItems = listOf(
    ScreenLists.HomeSubScreenRecent,
    ScreenLists.HomeSubScreenSearch,
    ScreenLists.HomeSubScreenPokemon,
    ScreenLists.HomeSubScreenBerry,
    ScreenLists.HomeSubScreenItem,
    ScreenLists.HomeSubScreenMove,
)

sealed class ScreenLists (
    val screenName: Int,
    val value: Int,
    val icon: Int,
    val route: String,
){
    // Todo bottomScreenItems
    data object HomeScreen:ScreenLists(
        screenName = R.string.home,
        value = 0,
        icon = R.drawable.home_24dp,
        route = "HomeScreen",
    )

    data object BoxScreen:ScreenLists(
        screenName = R.string.box,
        value = 1,
        icon = R.drawable.box_24dp,
        route = "BoxScreen",
    )

    data object LocalLinkScreen:ScreenLists(
        screenName = R.string.local_link,
        value = 2,
        icon = R.drawable.link_24dp,
        route = "LocalLinkScreen",
    )

    // Todo homeSubScreenItems
    data object HomeSubScreenRecent:ScreenLists(
        screenName = R.string.recent,
        value = 10,
        icon = R.drawable.recent_24dp,
        route = "HomeSubScreenRecent",
    )

    data object HomeSubScreenSearch:ScreenLists(
        screenName = R.string.search,
        value = 11,
        icon = R.drawable.search_24dp,
        route = "HomeSubScreenSearch",
    )

    data object HomeSubScreenPokemon:ScreenLists(
        screenName = R.string.pokemon,
        value = 12,
        icon = R.drawable.pokemon_24dp,
        route = "HomeSubScreenPokemon",
    )

    data object HomeSubScreenBerry:ScreenLists(
        screenName = R.string.berry,
        value = 13,
        icon = R.drawable.berry_24dp,
        route = "HomeSubScreenBerry",
    )

    data object HomeSubScreenItem:ScreenLists(
        screenName = R.string.item,
        value = 14,
        icon = R.drawable.item_24dp,
        route = "HomeSubScreenItem",
    )

    data object HomeSubScreenMove:ScreenLists(
        screenName = R.string.move,
        value = 15,
        icon = R.drawable.move_24dp,
        route = "HomeSubScreenMove",
    )
}
