package com.kiroku.app.ui.home

import com.kiroku.app.data.AppFontStyle
import com.kiroku.app.data.AppThemeMode
import com.kiroku.app.data.MediaCategory
import com.kiroku.app.data.MediaEntryEntity
import com.kiroku.app.data.StatusFilter
import java.text.Normalizer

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
    val overviewSheetOpen: Boolean = false,
    val editingEntry: MediaEntryEntity? = null,
    val statusNotice: String? = null,
    val tabCelebrationCount: Int = 0,
    val jumpEvent: Pair<Int, Long>? = null
) {
    val totalCount: Int
        get() = entries.size

    val doneCount: Int
        get() = entries.count { it.isDone }

    val progressFraction: Float
        get() = if (entries.isEmpty()) 0f else (doneCount.toFloat() / entries.size).coerceIn(0f, 1f)

    val overallTotalCount: Int
        get() = allEntries.size

    val overallDoneCount: Int
        get() = allEntries.count { it.isDone }

    fun categoryProgress(category: String): Pair<Int, Int> {
        var done = 0
        var total = 0
        for (entry in allEntries) {
            if (entry.category == category) {
                total++
                if (entry.isDone) done++
            }
        }
        return done to total
    }

    val visibleEntries: List<MediaEntryEntity>
        get() {
            val query = searchQuery.trim()
            return entries.filter { entry ->
                val matchesFilter = entry.matchesStatusFilter(statusFilter)
                val matchesSearch = query.isEmpty() ||
                    entry.title.contains(query, ignoreCase = true) ||
                    entry.japaneseTitle.contains(query, ignoreCase = true)
                matchesFilter && matchesSearch
            }
        }
}

fun MediaEntryEntity.matchesStatusFilter(filter: StatusFilter): Boolean = when (filter) {
    StatusFilter.ALL -> true
    StatusFilter.ACTIVE -> !isDone
    StatusFilter.DONE -> isDone
}

val JUMP_INDEX_BUCKETS: List<String> = listOf("#") + ('A'..'Z').map { it.toString() }

fun titleJumpBucket(title: String): String {
    val firstChar = title.trim().firstOrNull() ?: return "#"
    val normalized = Normalizer.normalize(firstChar.toString(), Normalizer.Form.NFD)
        .firstOrNull { it.isLetterOrDigit() }
        ?: firstChar
    val upper = normalized.uppercaseChar()
    return if (upper in 'A'..'Z') upper.toString() else "#"
}
