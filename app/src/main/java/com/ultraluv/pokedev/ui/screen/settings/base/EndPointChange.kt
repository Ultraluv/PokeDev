package com.ultraluv.pokedev.ui.screen.settings.base

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun EndPointChange(
    show: Boolean,
    reverse: Boolean,
    endPointExpand: EndPointExpand,
    onToggle: (Boolean) -> Unit,
    endPoint: @Composable () -> Unit,
) {
    val realShow = if (reverse) !show else show
    when (endPointExpand) {
        EndPointExpand.EndPointExpandNone -> {
            if (realShow) {
                endPoint()
            }
        }

        EndPointExpand.EndPointExpandColumn -> {
            Column {
                AnimatedVisibility(
                    visible = realShow,
                    modifier = Modifier.fillMaxSize()
                ) {
                    endPoint()
                }
            }
        }

        EndPointExpand.EndPointExpandBottomSheet -> {
            SettingBaseBottomSheet(
                show = realShow,
                onToggle = onToggle,
                endPoint = endPoint
            )
        }
    }
}