package com.ultraluv.pokedev.ui.screen.settings.base

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ultraluv.pokedev.ui.screen.settings.config.Setting
import com.ultraluv.pokedev.ui.screen.settings.config.SetRememberSettingValue
import com.ultraluv.pokedev.ui.screen.settings.config.getRememberSettingValue
import com.ultraluv.pokedev.ui.screen.settings.config.isRememberSetting

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddBaseSettingItem(
    imageVector: ImageVector,
    setting: Setting,
    subtitle: String? = null,
    enableExpand: EnableExpand,
    endPoint: @Composable (onToggle: (Boolean, Boolean) -> Unit) -> Unit,
    endPointExpand: EndPointExpand,
    reverse: Boolean,
) {
    val initialShow = if (isRememberSetting(setting)) {
        getRememberSettingValue(setting)
    } else {
        false
    }

    var show by rememberSaveable {
        mutableStateOf(initialShow)
    }

    SettingItem(
        itemIcon = {
            Icon(
                imageVector = imageVector,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = MaterialTheme.colorScheme.onBackground
            )
        },
        content = {
            Column {
                Text(
                    stringResource(setting.title),
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = subtitle.orEmpty().ifEmpty {
                        setting.subtitle?.let { stringResource(it) }.orEmpty()
                    },
                    fontSize = 14.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        },
        enableExpand = enableExpand,
        endPointExpand = endPointExpand,
        show = show,
        reverse = reverse,
        onToggle = { show = it },
        endPoint = {
            endPoint { toggle, back ->
                if (back) {
                    show = toggle
                }
            }
        }
    )

    SetRememberSettingValue(setting, show)
}
