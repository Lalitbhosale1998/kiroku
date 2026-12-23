package com.kiroku.app.ui.home

import com.kiroku.app.data.AppFontStyle
import com.kiroku.app.data.AppThemeMode
import com.kiroku.app.data.MediaCategory
import com.kiroku.app.data.MediaEntryEntity
import com.kiroku.app.data.StatusFilter

data class KirokuUiState(
    val selectedCategory: String = MediaCategory.ANIME,
    val loadedCategory: String = "",
    val categoryNavDirection: Int = 1,
    val allEntries: List<MediaEntryEntity> = emptyList(),
    val entries: List<MediaEntryEntity> = emptyList(),
    val statusFilter: StatusFilter = StatusFilter.ALL,
    val themeMode: AppThemeMode = AppThemeMode.AUTO,
    val fontStyle: AppFontStyle = AppFontStyle.AUTO,
    val isGridLayout: Boolean = false,
    val searchOpen: Boolean = false,
    val searchQuery: String = "",
    val addSheetOpen: Boolean = false,
    val editingEntry: MediaEntryEntity? = null,
    val statusNotice: String? = null,
    val tabCelebrationCount: Int = 0
) {
    val totalCount: Int
        get() = entries.size

    val doneCount: Int
        get() = entries.count { it.isDone }

    val progressFraction: Float
        get() = if (entries.isEmpty()) 0f else (doneCount.toFloat() / entries.size).coerceIn(0f, 1f)

    val visibleEntries: List<MediaEntryEntity>
        get() {
            val query = searchQuery.trim()
            return entries.filter { entry ->
                val matchesFilter = when (statusFilter) {
                    StatusFilter.ALL -> true
                    StatusFilter.ACTIVE -> !entry.isDone
                    StatusFilter.DONE -> entry.isDone
                }
                val matchesSearch = query.isEmpty() ||
                    entry.title.contains(query, ignoreCase = true) ||
                    entry.japaneseTitle.contains(query, ignoreCase = true)
                matchesFilter && matchesSearch
            }
        }
}
