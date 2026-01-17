package com.ultraluv.pokedev.ui.screen.main

sealed class Route(
    val route: String,
){
    data object RootRoute: Route(
        route = "Root"
    )

    data object SettingRoute: Route(
        route = "Setting"
    )
}