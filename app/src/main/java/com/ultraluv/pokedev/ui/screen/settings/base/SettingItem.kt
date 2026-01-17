package com.ultraluv.pokedev.ui.screen.settings.base

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingItem(
    itemIcon: @Composable () -> Unit,
    content: @Composable () -> Unit,
    enableExpand: EnableExpand,
    endPointExpand: EndPointExpand,
    show: Boolean,
    reverse: Boolean,
    onToggle: (Boolean) -> Unit,
    endPoint: @Composable () -> Unit,
) {
    val haptic = LocalHapticFeedback.current

    Box(
        modifier = Modifier
            .clickable {
                onToggle(!show)
                haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
            }
    ) {
        Column {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Box(
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 15.dp)
                ) {
                    itemIcon()
                }
                Box(modifier = Modifier.weight(1f)) {
                    content()
                }
                Box(modifier = Modifier.padding(end = 10.dp)) {
                    EnableChange(
                        show = show,
                        enableExpand = enableExpand,
                        onToggle = onToggle
                    )
                }
            }
            EndPointChange(
                show = show,
                reverse = reverse,
                endPointExpand = endPointExpand,
                onToggle = onToggle
            ) {
                endPoint()
            }
        }
    }
}


@Composable
@OptIn(ExperimentalMaterial3Api::class)
fun SettingBaseBottomSheet(
    show: Boolean,
    onToggle: (Boolean) -> Unit,
    endPoint: @Composable () -> Unit,
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    Box {
        if (show) {
            ModalBottomSheet(
                sheetState = sheetState,
                onDismissRequest = { onToggle(false) },
            ) {
                LazyColumn(
//                    modifier = Modifier
//                        .fillMaxSize(), // Todo 半屏
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        endPoint()
                    }
                }
            }
        }
    }
}