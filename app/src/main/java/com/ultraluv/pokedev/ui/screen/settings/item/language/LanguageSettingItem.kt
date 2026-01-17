package com.ultraluv.pokedev.ui.screen.settings.item.language

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Build
import android.provider.Settings
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.net.toUri
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import com.ultraluv.pokedev.util.language.ContextUtils.findActivity
import com.ultraluv.pokedev.util.language.ContextUtils.getCurrentLocaleString
import com.ultraluv.pokedev.util.language.ContextUtils.getLanguages
import com.ultraluv.pokedev.util.language.LanguageManager

@SuppressLint("LocalContextConfigurationRead")
@Composable
fun LanguageSettingItem(
    onToggle: (Boolean, Boolean) -> Unit,
) {
    val context = LocalContext.current

    val activity = context.findActivity()

    val lifecycleOwner = LocalLifecycleOwner.current

    var showEmbeddedLanguagePicker by rememberSaveable { mutableStateOf(false) }

    DisposableEffect(lifecycleOwner) {
        val observer = LifecycleEventObserver { _, event ->
            if (event == Lifecycle.Event.ON_RESUME) {
                if(showEmbeddedLanguagePicker){
                    onToggle(false, false)
                }else{
                    onToggle(false, true)
                }
            }
        }

        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
        }
    }

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        runCatching {
            val intent = Intent(
                Settings.ACTION_APP_LOCALE_SETTINGS,
                "package:${context.packageName}".toUri()
            )
            context.startActivity(intent)
        }.onFailure {
            showEmbeddedLanguagePicker = true
        }
    } else {
        showEmbeddedLanguagePicker = true
    }

    PickLanguageSheet(
        entries = remember {
            context.getLanguages()
        },
        selected = remember {
            context.getCurrentLocaleString()
        },
        onSelect = {
            val locale = if (it == "") {
                LocaleListCompat.getEmptyLocaleList()
            } else {
                LocaleListCompat.forLanguageTags(it)
            }
            AppCompatDelegate.setApplicationLocales(locale)
            LanguageManager.saveLanguage(context, it)

            // O.0
            activity?.recreate()
        },
        visible = showEmbeddedLanguagePicker,
        onDismiss = {
            showEmbeddedLanguagePicker = false
            onToggle(false, true)
        }
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PickLanguageSheet(
    entries: Map<String, String>,
    selected: String,
    onSelect: (String) -> Unit,
    visible: Boolean,
    onDismiss: () -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    AnimatedVisibility(
        visible = visible,
        modifier = Modifier.fillMaxSize()
    ){
        ModalBottomSheet(
            sheetState = sheetState,
            onDismissRequest = {
                onDismiss()
            },
        ) {
            Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                entries.entries.forEachIndexed { index, locale ->
                    val isSelected =
                        selected == locale.value || (selected.isEmpty() && index == 0)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable{
                                onSelect(locale.key)
                                onDismiss()
                            },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = isSelected,
                            onClick = {
                                onSelect(locale.key)
                                onDismiss()
                            }
                        )
                        Text(
                            text = locale.value,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}