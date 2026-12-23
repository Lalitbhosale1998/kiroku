package com.kiroku.app.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

private val Context.kirokuDataStore by preferencesDataStore(name = "kiroku_prefs")

data class KirokuPrefsSnapshot(
    val selectedCategory: String = MediaCategory.ANIME,
    val statusFilter: StatusFilter = StatusFilter.ALL,
    val themeMode: AppThemeMode = AppThemeMode.AUTO,
    val fontStyle: AppFontStyle = AppFontStyle.AUTO,
    val isGridLayout: Boolean = false
)

class KirokuPreferences(private val context: Context) {

    private object Keys {
        val SELECTED_CATEGORY = stringPreferencesKey("selected_category")
        val STATUS_FILTER = stringPreferencesKey("status_filter")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val FONT_STYLE = stringPreferencesKey("font_style")
        val IS_GRID_LAYOUT = booleanPreferencesKey("is_grid_layout")
        val INITIAL_ANIME_SEEDED = booleanPreferencesKey("initial_anime_seeded")
        val INITIAL_SERIES_GAMES_SEEDED = booleanPreferencesKey("initial_series_games_seeded")
    }

    val prefsFlow: Flow<KirokuPrefsSnapshot> = context.kirokuDataStore.data.map { prefs ->
        val rawCategory = prefs[Keys.SELECTED_CATEGORY] ?: MediaCategory.ANIME
        val category = if (rawCategory in MediaCategory.all) rawCategory else MediaCategory.ANIME
        val rawFilter = prefs[Keys.STATUS_FILTER] ?: StatusFilter.ALL.name
        val filter = runCatching { StatusFilter.valueOf(rawFilter) }.getOrDefault(StatusFilter.ALL)
        val rawTheme = prefs[Keys.THEME_MODE] ?: AppThemeMode.AUTO.name
        val theme = runCatching { AppThemeMode.valueOf(rawTheme) }.getOrDefault(AppThemeMode.AUTO)
        val rawFont = prefs[Keys.FONT_STYLE] ?: AppFontStyle.AUTO.name
        val font = runCatching { AppFontStyle.valueOf(rawFont) }.getOrDefault(AppFontStyle.AUTO)
        KirokuPrefsSnapshot(
            selectedCategory = category,
            statusFilter = filter,
            themeMode = theme,
            fontStyle = font,
            isGridLayout = prefs[Keys.IS_GRID_LAYOUT] ?: false
        )
    }

    suspend fun setSelectedCategory(category: String) {
        context.kirokuDataStore.edit { it[Keys.SELECTED_CATEGORY] = category }
    }

    suspend fun setStatusFilter(filter: StatusFilter) {
        context.kirokuDataStore.edit { it[Keys.STATUS_FILTER] = filter.name }
    }

    suspend fun setThemeMode(mode: AppThemeMode) {
        context.kirokuDataStore.edit { it[Keys.THEME_MODE] = mode.name }
    }

    suspend fun setFontStyle(style: AppFontStyle) {
        context.kirokuDataStore.edit { it[Keys.FONT_STYLE] = style.name }
    }

    suspend fun setGridLayout(isGrid: Boolean) {
        context.kirokuDataStore.edit { it[Keys.IS_GRID_LAYOUT] = isGrid }
    }

    suspend fun isInitialAnimeSeeded(): Boolean {
        return context.kirokuDataStore.data.first()[Keys.INITIAL_ANIME_SEEDED] ?: false
    }

    suspend fun setInitialAnimeSeeded(seeded: Boolean) {
        context.kirokuDataStore.edit { it[Keys.INITIAL_ANIME_SEEDED] = seeded }
    }

    suspend fun isInitialSeriesGamesSeeded(): Boolean {
        return context.kirokuDataStore.data.first()[Keys.INITIAL_SERIES_GAMES_SEEDED] ?: false
    }

    suspend fun setInitialSeriesGamesSeeded(seeded: Boolean) {
        context.kirokuDataStore.edit { it[Keys.INITIAL_SERIES_GAMES_SEEDED] = seeded }
    }
}
