package com.ultraluv.pokedev.activity

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.ultraluv.pokedev.ui.screen.main.MainScreen
import com.ultraluv.pokedev.ui.theme.PokeDevTheme
import com.ultraluv.pokedev.util.language.ContextUtils.applyAppLocale
import com.ultraluv.pokedev.util.language.LanguageManager
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PokeDevTheme {
                MainScreen()
            }
        }
    }

    override fun attachBaseContext(newBase: Context) {
        val localeContext = newBase.applyAppLocale()
        super.attachBaseContext(localeContext)
    }
}