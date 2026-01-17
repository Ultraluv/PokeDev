package com.ultraluv.pokedev.ui.screen.settings.base

sealed class EndPointExpand(
    val value: Int,
) {
    data object EndPointExpandNone : EndPointExpand(
        value = 0
    )

    data object EndPointExpandColumn : EndPointExpand(
        value = 1
    )

    data object EndPointExpandBottomSheet : EndPointExpand(
        value = 2
    )
}