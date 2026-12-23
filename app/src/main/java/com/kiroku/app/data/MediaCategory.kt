package com.kiroku.app.data

object MediaCategory {
    const val ANIME = "ANIME"
    const val SERIES = "SERIES"
    const val GAME = "GAME"

    val all = listOf(ANIME, SERIES, GAME)

    fun label(category: String): String = when (category) {
        SERIES -> "Series"
        GAME -> "Games"
        else -> "Anime"
    }

    fun singular(category: String): String = when (category) {
        SERIES -> "Series"
        GAME -> "Game"
        else -> "Anime"
    }

    fun ordinal(category: String): Int = when (category) {
        ANIME -> 0
        SERIES -> 1
        GAME -> 2
        else -> 0
    }
}

enum class StatusFilter(val label: String) {
    ALL("All"),
    ACTIVE("To Watch"),
    DONE("Done")
}

enum class AppThemeMode {
    AUTO,
    LIGHT,
    DARK
}

enum class AppFontStyle(val label: String) {
    AUTO("Font: Outfit"),
    KIWI("Font: Kiwi Maru"),
    WDXL("Font: WDXL")
}
