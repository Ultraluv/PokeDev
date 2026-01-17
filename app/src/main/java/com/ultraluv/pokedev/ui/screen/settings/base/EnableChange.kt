package com.ultraluv.pokedev.ui.screen.settings.base

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.ultraluv.pokedev.R

@Composable
fun EnableChange(
    show: Boolean,
    enableExpand: EnableExpand,
    onToggle: (Boolean) -> Unit,
) {
    val haptic = LocalHapticFeedback.current

    when (enableExpand) {
        EnableExpand.EnableExpandNone -> { /*Todo*/ }

        EnableExpand.EnableExpandNew -> {
            Box {
                IconButton(
                    onClick = {
                        onToggle(!show)
                        haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                    }
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(id = R.drawable.expand_circle_right_24dp),
                        contentDescription = null,
                        modifier = Modifier.size(24.dp),
                        tint = MaterialTheme.colorScheme.onBackground
                    )
                }
            }
        }

        EnableExpand.EnableExpandSwitch -> {
            Switch(
                modifier = Modifier
                    .scale(0.8f),
                checked = show,
                onCheckedChange = {
                    // Todo SecondExpand
                    onToggle(!show)
                    haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                },
            )
        }

        EnableExpand.EnableExpandCircle -> {
            Box {
                IconButton(
                    onClick = {
                        onToggle(!show)
                        haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                    }
                ) {
                    if(!show){
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.expand_circle_down_24dp),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    } else{
                        Icon(
                            imageVector = ImageVector.vectorResource(id = R.drawable.expand_circle_up_24dp),
                            contentDescription = null,
                            modifier = Modifier.size(24.dp),
                            tint = MaterialTheme.colorScheme.onBackground
                        )
                    }
                }
            }
        }
    }
}