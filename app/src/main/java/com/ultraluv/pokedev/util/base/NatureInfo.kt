package com.ultraluv.pokedev.util.base

data class Nature(
    val attack: Float,
    val defense: Float,
    val specialAttack: Float,
    val specialDefense: Float,
    val speed: Float,
)

enum class Natures(val nature: Nature, val label: String, val index: Int) {
    // 攻击 +10%
    Lonely(Nature(1.1f, 0.9f, 1.0f, 1.0f, 1.0f), "怕寂寞", 0),
    Adamant(Nature(1.1f, 1.0f, 0.9f, 1.0f, 1.0f), "固执", 1),
    Naughty(Nature(1.1f, 1.0f, 1.0f, 0.9f, 1.0f), "顽皮", 2),
    Brave(Nature(1.1f, 1.0f, 1.0f, 1.0f, 0.9f), "勇敢", 3),

    // 防御 +10%
    Bold(Nature(0.9f, 1.1f, 1.0f, 1.0f, 1.0f), "大胆", 4),
    Impish(Nature(1.0f, 1.1f, 0.9f, 1.0f, 1.0f), "淘气", 5),
    Lax(Nature(1.0f, 1.1f, 1.0f, 0.9f, 1.0f), "乐天", 6),
    Relaxed(Nature(1.0f, 1.1f, 1.0f, 1.0f, 0.9f), "悠闲", 7),

    // 特攻 +10%
    Modest(Nature(0.9f, 1.0f, 1.1f, 1.0f, 1.0f), "内敛", 8),
    Mild(Nature(1.0f, 0.9f, 1.1f, 1.0f, 1.0f), "慢吞吞", 9),
    Rash(Nature(1.0f, 1.0f, 1.1f, 0.9f, 1.0f), "马虎", 10),
    Quiet(Nature(1.0f, 1.0f, 1.1f, 1.0f, 0.9f), "冷静", 11),

    // 特防 +10%
    Calm(Nature(0.9f, 1.0f, 1.0f, 1.1f, 1.0f), "温和", 12),
    Gentle(Nature(1.0f, 0.9f, 1.0f, 1.1f, 1.0f), "温顺", 13),
    Careful(Nature(1.0f, 1.0f, 0.9f, 1.1f, 1.0f), "慎重", 14),
    Sassy(Nature(1.0f, 1.0f, 1.0f, 1.1f, 0.9f), "自大", 15),

    // 速度 +10%
    Timid(Nature(0.9f, 1.0f, 1.0f, 1.0f, 1.1f), "胆小", 16),
    Hasty(Nature(1.0f, 0.9f, 1.0f, 1.0f, 1.1f), "急躁" ,17),
    Jolly(Nature(1.0f, 1.0f, 0.9f, 1.0f, 1.1f), "爽朗" ,18),
    Naive(Nature(1.0f, 1.0f, 1.0f, 0.9f, 1.1f), "天真", 19),

    // 中性
    Hardy(Nature(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), "勤奋", 20),
    Docile(Nature(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), "坦率", 21),
    Serious(Nature(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), "认真", 22),
    Bashful(Nature(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), "害羞", 23),
    Quirky(Nature(1.0f, 1.0f, 1.0f, 1.0f, 1.0f), "浮躁", 24);

    companion object {
        fun fromIndex(index: Int): Natures? {
            return entries.find { it.index == index }
        }
    }
}