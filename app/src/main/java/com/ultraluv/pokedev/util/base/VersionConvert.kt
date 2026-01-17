package com.ultraluv.pokedev.util.base

import android.content.Context
import com.ultraluv.pokedev.R

val VersionMap = mapOf(
    // 第一世代
    "red-blue" to R.string.red_blue,
    "yellow" to R.string.yellow,

    // 第二世代
    "gold-silver" to R.string.gold_silver,
    "crystal" to R.string.crystal,

    // 第三世代
    "ruby-sapphire" to R.string.ruby_sapphire,
    "emerald" to R.string.emerald,
    "firered-leafgreen" to R.string.firered_leafgreen,

    // 第三世代-旁支
    "colosseum" to R.string.colosseum,
    "xd" to R.string.xd,

    // 第四世代
    "diamond-pearl" to R.string.diamond_pearl,
    "platinum" to R.string.platinum,
    "heartgold-soulsilver" to R.string.heartgold_soulsilver,

    // 第五世代
    "black-white" to R.string.black_white,
    "black-2-white-2" to R.string.black_2_white_2,

    // 第六世代
    "x-y" to R.string.x_y,
    "omega-ruby-alpha-sapphire" to R.string.omega_ruby_alpha_sapphire,

    // 第七世代
    "sun-moon" to R.string.sun_moon,
    "ultra-sun-ultra-moon" to R.string.ultra_sun_ultra_moon,
    "lets-go-pikachu-lets-go-eevee" to R.string.lets_go_pikachu_lets_go_eevee,

    // 第八世代
    "sword-shield" to R.string.sword_shield,
    "brilliant-diamond-and-shining-pearl" to R.string.brilliant_diamond_and_shining_pearl,
    "legends-arceus" to R.string.legends_arceus,

    // 第九世代
    "scarlet-violet" to R.string.scarlet_violet
)


fun getVersionLocaleName(context: Context, versionEn: String): String {
    val resId = VersionMap[versionEn]
    return resId?.let { context.getString(it) } ?: versionEn
}
