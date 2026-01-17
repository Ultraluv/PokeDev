package com.ultraluv.pokedev.ui.screen.settings.base

sealed class EnableExpand(
    val value: Int,
) {
    data object EnableExpandNone : EnableExpand(
        value = 0
    )

    data object EnableExpandSwitch : EnableExpand(
        value = 1
    )

    data object EnableExpandNew : EnableExpand(
        value = 2
    )

    data object EnableExpandCircle : EnableExpand(
        value = 3
    )
}